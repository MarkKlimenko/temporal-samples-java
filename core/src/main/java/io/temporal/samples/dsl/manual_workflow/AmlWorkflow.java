package io.temporal.samples.dsl.manual_workflow;

import io.temporal.workflow.SignalMethod;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;
import java.util.Map;

@WorkflowInterface
public interface AmlWorkflow {

  @WorkflowMethod
  Map<String, Object> run(String paymentId);

  @SignalMethod
  void AwaitAmlOfficerDecision(Map<String, Object> decision);
}
