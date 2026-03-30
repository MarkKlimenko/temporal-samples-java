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
        "dsl-workflowe7942741-e650-4cb7-b4b7-70ce048f1c6d"; // передаём сюда Id, берем из админки
    // пока что
    String signalName = "Listener2";
    Map<String, Object> context = Map.of("approvedBy" + signalName, "user123");

    WorkflowStub stub = client.newUntypedWorkflowStub(workflowId);
    stub.signal(signalName, context);

    System.out.println("Signal sent to: " + workflowId);
  }
}
