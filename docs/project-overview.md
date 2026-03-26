---
name: Project Overview
description: High-level overview of the samples-java Temporal repository structure and purpose
---

Repository of Temporal Java SDK samples demonstrating a wide range of workflow patterns, integrations, and best practices.

## Structure

Three Gradle modules declared in `settings.gradle`:
- **`core/`** — 41+ standalone samples, each a self-contained package under `io.temporal.samples.*`
- **`springboot/`** — SpringBoot 2/3 integration samples (REST, Kafka, Apache Camel, Actuator)
- **`springboot-basic/`** — Minimal SpringBoot example

## Running Locally

Requires a running local Temporal server:
```bash
temporal server start-dev
```

## Java Versions

- **core/** — Java 11
- **springboot/** — Java 17 (SpringBoot 3.x)
- Active SpringBoot major version: controlled by `use-springboot3=false` in `gradle.properties`
