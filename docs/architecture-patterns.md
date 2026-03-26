---
name: Architecture Patterns
description: Common Temporal SDK patterns used across all samples in this repo
---

## Standard Sample Structure

Every sample follows this layout:
```
<sample>/
├── <Name>Workflow.java         # @WorkflowInterface with @WorkflowMethod
├── <Name>WorkflowImpl.java     # Workflow implementation (must be deterministic)
├── <Name>Activities.java       # @ActivityInterface with @ActivityMethod(s)
├── <Name>ActivitiesImpl.java   # Activity implementation (can do I/O)
├── Starter.java                # Main class: registers worker + starts workflow
└── <Name>WorkflowTest.java     # Unit test using TestWorkflowRule
```

## Critical Determinism Constraint

Workflow implementations must be **fully deterministic**:
- No direct I/O
- No `System.currentTimeMillis()`
- No `Thread.sleep()`
- No random
- All non-deterministic work goes in **activities**

## Testing Pattern

Tests use `TestWorkflowRule` (from `temporal-testing`) — spins up an in-memory Temporal test server. Activities typically mocked with Mockito:

```java
@Rule
public TestWorkflowRule testWorkflowRule =
    TestWorkflowRule.newBuilder()
        .setWorkflowTypes(MyWorkflowImpl.class)
        .build();
```

## Key Patterns Demonstrated

| Pattern | Sample(s) |
|---|---|
| SAGA / compensation | `bookingsaga`, `bookingsyncsaga`, `hello/HelloSaga` |
| Signal batching | `moneybatch` |
| Update-with-Start (early return) | `earlyreturn`, `bookingsyncsaga` |
| Continue-as-new | `batch/iterator` |
| Task routing (host pinning) | `fileprocessing` |
| Interceptors (cross-cutting) | `countinterceptor`, `autoheartbeat`, `retryonsignalinterceptor` |
| Payload codecs (encrypt/encode) | `encryptedpayloads`, `encodefailures` |
| Nexus (cross-namespace) | `nexus`, `nexuscancellation`, `nexuscontextpropagation` |
| Worker versioning | `workerversioning` |
| DSL (JSON-defined steps) | `dsl` |
| Updatable timer | `updatabletimer` |
| Safe message passing | `safemessagepassing` |
