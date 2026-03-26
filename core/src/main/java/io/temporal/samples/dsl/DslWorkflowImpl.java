package io.temporal.samples.dsl;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.failure.ActivityFailure;
import io.temporal.failure.ApplicationFailure;
import io.temporal.samples.dsl.model.Flow;
import io.temporal.samples.dsl.model.FlowAction;
import io.temporal.workflow.ActivityStub;
import io.temporal.workflow.Workflow;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DslWorkflowImpl implements DslWorkflow {
  @Override
  public Map<String, Object> run(Flow flow, String input) {
    try {
      return runActions(flow, input);
    } catch (ActivityFailure e) {
      throw ApplicationFailure.newFailure(
          "failing execution after compensation initiated", e.getCause().getClass().getName());
    }
  }

  private Map<String, Object> runActions(Flow flow, String input) {
    Map<String, Object> context = new HashMap<>();
    context.put("input", input);

    for (FlowAction action : flow.getActions()) {
      // build activity options
      ActivityOptions.Builder activityOptionsBuilder = ActivityOptions.newBuilder();
      activityOptionsBuilder.setStartToCloseTimeout(
          Duration.ofSeconds(action.getStartToCloseSec()));
      if (action.getRetries() > 0) {
        activityOptionsBuilder.setRetryOptions(
            RetryOptions.newBuilder().setMaximumAttempts(action.getRetries()).build());
      }

      // create untyped activity
      ActivityStub activityStub = Workflow.newUntypedActivityStub(activityOptionsBuilder.build());


      // execute activity and update context
      Map<String, Object> result = activityStub.execute(action.getAction(), Map.class, context);
      context.putAll(result);
    }

    return context;
  }
}
