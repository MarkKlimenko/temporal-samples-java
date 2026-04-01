package io.temporal.samples.dsl.workflow;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.common.converter.EncodedValues;
import io.temporal.failure.ActivityFailure;
import io.temporal.failure.ApplicationFailure;
import io.temporal.samples.dsl.model.Flow;
import io.temporal.samples.dsl.model.FlowAction;
import io.temporal.workflow.ActivityStub;
import io.temporal.workflow.CancellationScope;
import io.temporal.workflow.DynamicSignalHandler;
import io.temporal.workflow.DynamicWorkflow;
import io.temporal.workflow.Workflow;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class GenericDslWorkflow implements DynamicWorkflow {

  private final Map<String, Map<String, Object>> receivedSignals = new HashMap<>();

  @Override
  public Object execute(EncodedValues args) {
    System.out.println("Starting workflow...");
    Map<String, Object> input = args.get(1, Map.class);
    Flow flow = args.get(0, Flow.class);

    Workflow.registerListener(
        (DynamicSignalHandler)
            (signalName, encodedArgs) -> {
              Map<String, Object> signalData =
                  encodedArgs.get(0, Map.class) != null
                      ? encodedArgs.get(0, Map.class)
                      : new HashMap<>();
              receivedSignals.put(signalName, signalData);
            });

    try {
      return runActions(flow, input);
    } catch (ActivityFailure e) {
      throw ApplicationFailure.newFailure(
          "failing execution after compensation initiated", e.getCause().getClass().getName());
    }
  }

  private Map<String, Object> runActions(Flow flow, Map<String, Object> input) {
    Map<String, Object> context = new HashMap<>();
    context.put("input", input);

    for (FlowAction action : flow.getActions()) {
      if ("listener".equals(action.getType())) {
        String signalName = action.getName();
        AtomicBoolean timedOut = new AtomicBoolean(false);

        CancellationScope timerScope =
            Workflow.newCancellationScope(
                () ->
                    Workflow.newTimer(Duration.ofSeconds(action.getStartToCloseSec()))
                        .thenApply(
                            v -> {
                              timedOut.set(true);
                              return null;
                            }));
        timerScope.run();

        Workflow.await(() -> receivedSignals.containsKey(signalName) || timedOut.get());

        if (!timedOut.get()) {
          timerScope.cancel("signal received");
          context.putAll(receivedSignals.get(signalName));
        } else {
          throw ApplicationFailure.newNonRetryableFailure(
              "Signal " + signalName + " not received", "SignalNotReceived");
        }
      } else if ("activity".equals(action.getType())) {
        ActivityOptions.Builder activityOptionsBuilder = ActivityOptions.newBuilder();
        activityOptionsBuilder.setStartToCloseTimeout(
            Duration.ofSeconds(action.getStartToCloseSec()));
        if (action.getRetries() > 0) {
          activityOptionsBuilder.setRetryOptions(
              RetryOptions.newBuilder().setMaximumAttempts(action.getRetries()).build());
        }

        ActivityStub activityStub = Workflow.newUntypedActivityStub(activityOptionsBuilder.build());
        Map<String, Object> result = activityStub.execute(action.getName(), Map.class, context);

        context.putAll(result);
      } else {
        throw new IllegalArgumentException("Unknown action type: " + action.getType());
      }
    }

    return context;
  }
}
