---
name: Core Samples Inventory
description: Full inventory of all core samples in io.temporal.samples.* with descriptions
---

## hello/ — 30+ mini-samples (single-file each)

| Sample | Description |
|---|---|
| HelloActivity | Basic activity execution |
| HelloActivityRetry | Activity retry logic |
| HelloActivityExclusiveChoice | Conditional activity execution |
| HelloAsync | Asynchronous workflows |
| HelloAsyncActivityCompletion | Async activity completion |
| HelloAsyncLambda | Using lambdas in workflows |
| HelloAwait | Await pattern for blocking operations |
| HelloCancellationScope | Cancellation handling |
| HelloCancellationScopeWithTimer | Cancellation with timers |
| HelloChild | Child workflow execution |
| HelloCron | Cron-based scheduled workflows |
| HelloDelayedStart | Delayed workflow start |
| HelloDetachedCancellationScope | Detached cancellation scope |
| HelloDynamic | Dynamic workflow invocation |
| HelloEagerWorkflowStart | Eager workflow startup |
| HelloException | Exception handling |
| HelloLocalActivity | Local activity execution |
| HelloParallelActivity | Parallel activity execution |
| HelloPeriodic | Periodic workflow execution |
| HelloPolymorphicActivity | Polymorphic activity patterns |
| HelloQuery | Workflow queries |
| HelloSaga | Saga pattern implementation |
| HelloSchedules | Scheduled workflows |
| HelloSignal | Signal handling |
| HelloSearchAttributes | Using search attributes |
| HelloTypedSearchAttributes | Typed search attributes |
| HelloSideEffect | Side effects in workflows |
| HelloUpdate | Workflow updates |
| HelloSignalWithTimer | Signals with timers |
| HelloSignalWithStartAndWorkflowInit | Signal-with-start + initialization |
| HelloAccumulator | Accumulating workflow values |

---

## Workflow Patterns

| Package | Description |
|---|---|
| `asyncchild` | Typed async child workflows |
| `asyncuntypedchild` | Untyped async child workflows |
| `bookingsaga` | SAGA pattern (async) — trip booking with compensation |
| `bookingsyncsaga` | SAGA pattern (sync via Update) |
| `earlyreturn` | Update-with-Start — early response to caller mid-workflow |
| `safemessagepassing` | Best practices for signals/updates, state management, continue-as-new |
| `updatabletimer` | Blocking sleep updatable via signal (Workflow.await) |
| `sleepfordays` | Extended periodic sleep over days |
| `packetdelivery` | Parallel paths with signals, cancellation, progress tracking |
| `moneytransfer` | Distributed money transfer, separate workflow/activity workers |
| `moneybatch` | Signal batching via signal-with-start |

---

## Batch Processing

| Package | Approach |
|---|---|
| `batch/iterator` | Parallel child workflows + continue-as-new |
| `batch/slidingwindow` | Sliding window of concurrent processing workflows |
| `batch/heartbeatingactivity` | Single activity with heartbeat storing progress |

---

## Polling Patterns

| Package | Description |
|---|---|
| `polling/frequent` | Frequent polling in activity |
| `polling/infrequent` | Infrequent polling (timer-based) |
| `polling/infrequentwithretryafter` | Polling respecting RetryAfter header |
| `polling/periodicsequence` | Periodic polling via child workflows |

---

## Nexus (cross-boundary integrations)

| Package | Description |
|---|---|
| `nexus` | Basic Nexus service (caller / handler / service sub-packages) |
| `nexuscancellation` | Cancel Nexus operations with WAIT_REQUESTED |
| `nexuscontextpropagation` | Propagate MDC context from workflow to Nexus ops |
| `nexusmultipleargs` | Multiple input arguments in Nexus operation |

---

## Security & Configuration

| Package | Description |
|---|---|
| `ssl` | mTLS + custom CA |
| `apikey` | API Key auth for Temporal Cloud |
| `encryptedpayloads` | CryptCodec payload encryption |
| `encodefailures` | SimplePrefixPayloadCodec for failure messages |
| `keymanagementencryption/awsencryptionsdk` | AWS KMS encryption via AWS Encryption SDK |
| `envconfig` | TOML config for multiple environments |

---

## Interceptors

| Package | Description |
|---|---|
| `countinterceptor` | Count workflow/activity/signal/query invocations |
| `customannotation` | Custom annotations via interceptor (benign exceptions) |
| `excludefrominterceptor` | Exclude specific types from interceptor |
| `retryonsignalinterceptor` | Retry failed activity via external signal |
| `autoheartbeat` | Auto-heartbeat via interceptor (no explicit calls needed) |

---

## Payload Converters

| Package | Description |
|---|---|
| `payloadconverter/cloudevents` | CloudEvents format payload converter |
| `payloadconverter/crypto` | Jackson-json-crypto payload encryption |

---

## Observability

| Package | Description |
|---|---|
| `metrics` | Prometheus metrics scrape endpoint |
| `tracing` | OpenTelemetry + Jaeger distributed tracing |
| `listworkflows` | Custom search attributes + ListWorkflowExecutionsRequest |
| `customchangeversion` | Upsert search attribute on getVersion change |

---

## Other

| Package | Description |
|---|---|
| `dsl` | JSON-defined DSL workflow steps (generic workflow engine) |
| `workerversioning` | Auto-upgrading + pinned workflows for safe deployments |
| `fileprocessing` | Task routing — activities pinned to specific host |
| `peractivityoptions` | Per-activity-type options via WorkflowImplementationOptions |
| `terminateworkflow` | Programmatic workflow termination via Client API |
| `getresultsasync` | WorkflowStub.getResultAsync for async result retrieval |
| `common` | Shared utilities (QueryWorkflowExecution) |

---

## SpringBoot Samples (`springboot/`)

| Package | Description |
|---|---|
| `hello` | Basic SpringBoot web interface for greeting workflows |
| `actuator` | Custom Actuator endpoint: registered workflows/activities per task queue |
| `camel` | Apache Camel routes integrated with Temporal for order processing |
| `customize` | Optimized client, worker factory, and worker options configuration |
| `kafka` | Kafka request/reply integration with workflows |
| `metrics` | SDK metrics with SpringBoot Actuator |
| `update` | Synchronous Update pattern for inventory management |

---

## SpringBoot-Basic (`springboot-basic/`)

Minimal `hello` workflow — no extra dependencies beyond `temporal-spring-boot-starter`.
