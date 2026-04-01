package io.temporal.samples.dsl.manual_workflow;

import io.temporal.client.WorkflowClient;
import io.temporal.envconfig.ClientConfigProfile;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import java.io.IOException;

// ./gradlew -q execute -PmainClass=io.temporal.samples.dsl.manual_workflow.WorkflowRegistrator
public class WorkflowRegistrator {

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

    WorkerFactory factory = WorkerFactory.newInstance(client);
    Worker worker = factory.newWorker("dsl-task-queue");
    worker.registerWorkflowImplementationTypes(AmlWorkflowImpl.class);

    factory.start();
    System.out.println("AmlWorkflow worker started on task queue: dsl-task-queue");
  }
}
