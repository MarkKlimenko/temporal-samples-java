package io.temporal.samples.dsl.manual_workflow;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.envconfig.ClientConfigProfile;
import io.temporal.serviceclient.WorkflowServiceStubs;
import java.io.IOException;
import java.util.UUID;

// ./gradlew -q execute -PmainClass=io.temporal.samples.dsl.manual_workflow.Starter
public class Starter {

  public static void main(String[] args) {
    ClientConfigProfile profile;
    try {
      profile = ClientConfigProfile.load();
    } catch (IOException e) {
      throw new RuntimeException("Failed to load client configuration", e);
    }

    WorkflowServiceStubs service =
        WorkflowServiceStubs.newServiceStubs(profile.toWorkflowServiceStubsOptions());
    WorkflowClient client = WorkflowClient.newInstance(service, profile.toWorkflowClientOptions());

    AmlWorkflow workflow =
        client.newWorkflowStub(
            AmlWorkflow.class,
            WorkflowOptions.newBuilder()
                .setWorkflowId("manual-aml-" + UUID.randomUUID())
                .setTaskQueue("dsl-task-queue")
                .build());

    // Async start so we can optionally send a signal below
    WorkflowClient.start(workflow::run, "13513");

    // Uncomment to send the officer decision signal (needed when aggregatedScore >= 40):
    // workflow.awaitAmlOfficerDecision(Map.of("approvedBy", "officer123", "decision", "APPROVED"));

    System.out.println("Workflow started.");
  }
}
