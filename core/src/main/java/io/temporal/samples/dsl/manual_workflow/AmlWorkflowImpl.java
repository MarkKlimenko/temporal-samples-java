package io.temporal.samples.dsl.manual_workflow;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.failure.ApplicationFailure;
import io.temporal.samples.dsl.worker.DslActivities;
import io.temporal.workflow.Workflow;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class AmlWorkflowImpl implements AmlWorkflow {

  // Signal payload set by awaitAmlOfficerDecision(); null until signal arrives
  private Map<String, Object> officerDecision = null;

  private final DslActivities activities =
      Workflow.newActivityStub(
          DslActivities.class,
          ActivityOptions.newBuilder()
              .setStartToCloseTimeout(Duration.ofSeconds(30))
              .setRetryOptions(RetryOptions.newBuilder().setMaximumAttempts(10).build())
              .build());

  @Override
  public Map<String, Object> run(String paymentId) {
    Map<String, Object> context = new HashMap<>();
    context.put("paymentId", paymentId);

    // Sequential AML checks — each activity enriches the shared context map
    context.putAll(activities.createAmlProcess(context));
    context.putAll(activities.getUserInformation(context));
    context.putAll(activities.getPaymentInformation(context));
    context.putAll(activities.checkBlackListUsaOfac(context));
    context.putAll(activities.checkBlackListUkOfsi(context));
    context.putAll(activities.checkPaymentSumsub(context));
    context.putAll(activities.aggregateAmlResult(context));

    // Condition: require manual officer review when aggregatedScore >= 40
    Object aggregatedScore = context.get("aggregatedScore");
    if (aggregatedScore instanceof Number && ((Number) aggregatedScore).intValue() >= 40) {
      boolean signalReceived =
          Workflow.await(Duration.ofMinutes(2), () -> officerDecision != null);
      if (!signalReceived) {
        throw ApplicationFailure.newNonRetryableFailure(
            "Signal AwaitAmlOfficerDecision not received within timeout", "SignalNotReceived");
      }
      context.putAll(officerDecision);
    }

    context.putAll(activities.logAmlReport(context));

    return context;
  }

  @Override
  public void awaitAmlOfficerDecision(Map<String, Object> decision) {
    this.officerDecision = decision;
  }
}
