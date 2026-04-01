package io.temporal.samples.dsl.manual_workflow;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.failure.ApplicationFailure;
import io.temporal.workflow.ActivityStub;
import io.temporal.workflow.Workflow;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class AmlWorkflowImpl implements AmlWorkflow {
    private Map<String, Object> officerDecision = null;

    private final ActivityStub activities =
            Workflow.newUntypedActivityStub(
                    ActivityOptions.newBuilder()
                            .setStartToCloseTimeout(Duration.ofSeconds(30))
                            .setRetryOptions(RetryOptions.newBuilder().setMaximumAttempts(10).build())
                            .build());

    @Override
    @SuppressWarnings("unchecked")
    public Map<String, Object> run(String paymentId) {
        Map<String, Object> context = new HashMap<>();
        context.put("paymentId", paymentId);

        execute("CreateAmlProcess", context);
        execute("GetUserInformation", context);
        execute("GetPaymentInformation", context);
        execute("CheckBlackListUsaOfac", context);
        execute("CheckBlackListUkOfsi", context);
        execute("CheckPaymentSumsub", context);
        execute("AggregateAmlResult", context);

        if (getAggregatedScore(context) >= 40) {
            boolean signalReceived = Workflow.await(Duration.ofMinutes(2), () -> officerDecision != null);
            if (!signalReceived) {
                throw ApplicationFailure.newNonRetryableFailure(
                        "Signal AwaitAmlOfficerDecision not received within timeout", "SignalNotReceived");
            }
            context.putAll(officerDecision);
        }

        execute("LogAmlReport", context);

        return context;
    }

    @Override
    public void AwaitAmlOfficerDecision(Map<String, Object> decision) {
        this.officerDecision = decision;
    }

    private void execute(String activityName, Map<String, Object> context) {
        context.putAll(activities.execute(activityName, Map.class, context));
    }

    private int getAggregatedScore(Map<String, Object> context) {
        return (int) context.get("aggregatedScore");
    }
}
