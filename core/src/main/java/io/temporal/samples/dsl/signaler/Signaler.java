package io.temporal.samples.dsl.signaler;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowStub;
import io.temporal.envconfig.ClientConfigProfile;
import io.temporal.serviceclient.WorkflowServiceStubs;
import java.io.IOException;
import java.util.Map;

// ./gradlew -q execute -PmainClass=io.temporal.samples.dsl.signaler.Signaler
public class Signaler {
  public static void main(String[] args) throws IOException {
    ClientConfigProfile profile = ClientConfigProfile.load();
    WorkflowServiceStubs service =
        WorkflowServiceStubs.newServiceStubs(profile.toWorkflowServiceStubsOptions());
    WorkflowClient client = WorkflowClient.newInstance(service, profile.toWorkflowClientOptions());

    String workflowId =
        "dsl-workflowa8821660-d61c-4125-806f-05cfc5dca42d"; // передаём сюда Id, берем из админки
    // пока что
    String signalName = "Five";
    Map<String, Object> context = Map.of("approvedBy", "user123");

    WorkflowStub stub = client.newUntypedWorkflowStub(workflowId);
    stub.signal(signalName, context);

    System.out.println("Signal sent to: " + workflowId);
  }
}
