package io.temporal.samples.dsl.workflow;

import io.temporal.client.WorkflowClient;
import io.temporal.envconfig.ClientConfigProfile;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import java.io.IOException;

// ./gradlew -q execute -PmainClass=io.temporal.samples.dsl.workflow.StarterWorkflowRegistrator
public class StarterWorkflowRegistrator {

  public static void main(String[] args) {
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

    //
    // Start workflow worker (handles Workflow Tasks)
    WorkerFactory factory = WorkerFactory.newInstance(client);
    Worker worker = factory.newWorker("dsl-task-queue");
    worker.registerWorkflowImplementationTypes(GenericDslWorkflow.class);
    factory.start();

    System.out.println("Workflow registered.");
  }
}
