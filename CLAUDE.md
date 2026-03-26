 # CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Scope

Currently only working in `core/src/main/java/io/temporal/samples/dsl/`. Do not make changes outside this directory.

## Build & Test Commands

```bash
# Build all modules (also runs spotlessApply auto-format and ErrorProne static analysis)
./gradlew build

# Run all tests
./gradlew test

# Run a single test class
./gradlew test --tests io.temporal.samples.moneybatch.TransferWorkflowTest

# Check code formatting (does NOT auto-fix)
./gradlew spotlessCheck

# Auto-fix code formatting (runs automatically before compile)
./gradlew spotlessApply

# Run SpringBoot samples
./gradlew :springboot:bootRun        # port 3030
./gradlew :springboot-basic:bootRun
```

**Important:** `compileJava` depends on `spotlessApply`, so formatting is applied automatically on every build. The compiler uses `-Werror` (warnings as errors), and ErrorProne runs static analysis on every compile.

## Project Structure

Three Gradle modules declared in `settings.gradle`:

- **`core/`** — 40+ standalone Temporal SDK samples covering: hello world variants, signals/queries/updates, timers, child workflows, sagas, async execution, interceptors, payload converters, metrics/tracing, DSL workflows, Nexus integration, and more. Each sample is a self-contained package under `io.temporal.samples.*`.
- **`springboot/`** — SpringBoot 2/3 integration samples with REST, Thymeleaf UI, JPA, Kafka, Apache Camel, and Actuator endpoints.
- **`springboot-basic/`** — Minimal SpringBoot example with no extra dependencies beyond `temporal-spring-boot-starter`.

Samples require a running local Temporal server (via Temporal CLI: `temporal server start-dev`).

## Architecture Patterns

Every sample follows the same Temporal SDK structure:

```
<sample>/
├── <Name>Workflow.java         # @WorkflowInterface with @WorkflowMethod
├── <Name>WorkflowImpl.java     # Workflow implementation (must be deterministic)
├── <Name>Activities.java       # @ActivityInterface with @ActivityMethod(s)
├── <Name>ActivitiesImpl.java   # Activity implementation (can do I/O)
├── Starter.java                # Main class: registers worker + starts workflow
└── <Name>WorkflowTest.java     # Unit test using TestWorkflowRule
```

**Critical constraint:** Workflow implementations must be fully deterministic — no direct I/O, no `System.currentTimeMillis()`, no `Thread.sleep()`, no random. All non-deterministic work goes in activities.

**Testing pattern:** Tests use `TestWorkflowRule` (from `temporal-testing`) which spins up an in-memory Temporal test server. Activities are typically mocked with Mockito:

```java
@Rule
public TestWorkflowRule testWorkflowRule =
    TestWorkflowRule.newBuilder()
        .setWorkflowTypes(MyWorkflowImpl.class)
        .build();
```

**Java version:** Core module targets Java 11; SpringBoot 3.x targets Java 17. The active SpringBoot major version is controlled by `gradle.properties` (`use-springboot3=false` by default).
