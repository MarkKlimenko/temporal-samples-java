package io.temporal.samples.dsl;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.client.WorkflowStub;
import io.temporal.envconfig.ClientConfigProfile;
import io.temporal.samples.dsl.model.Flow;
import io.temporal.serviceclient.WorkflowServiceStubs;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

// ./gradlew -q execute -PmainClass=io.temporal.samples.dsl.Starter
public class Starter {

  public static void main(String[] args) {
    Flow flow = getFlowFromResource();

    // Load configuration from environment and files
    ClientConfigProfile profile;
    try {
      profile = ClientConfigProfile.load();
    } catch (IOException e) {
      throw new RuntimeException("Failed to load client configuration", e);
    }

    WorkflowServiceStubs service =
        WorkflowServiceStubs.newServiceStubs(profile.toWorkflowServiceStubsOptions());
    WorkflowClient client = WorkflowClient.newInstance(service, profile.toWorkflowClientOptions());

    // Trigger workflow execution
    WorkflowStub workflow =
        client.newUntypedWorkflowStub(
            "flow1",
            WorkflowOptions.newBuilder()
                .setWorkflowId("dsl-workflow" + UUID.randomUUID())
                .setTaskQueue("dsl-task-queue")
                .build());

    workflow.start(flow, Map.of("paymentId", "13513"));

    // workflow.signal("Five", Map.of("approvedBy", "user123"));

    System.out.println("Workflow started.");
  }

  private static Flow getFlowFromResource() {
    ObjectMapper objectMapper = new ObjectMapper();
    try {
      return objectMapper.readValue(
          Starter.class.getClassLoader().getResource("dsl/sampleflow.json"), Flow.class);
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }
}
