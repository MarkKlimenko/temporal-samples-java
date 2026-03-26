---
name: Build & Tooling
description: Gradle build commands, code quality tools, and Java version constraints
---

## Key Commands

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

## Important Build Behaviors

- `compileJava` depends on `spotlessApply` — formatting auto-applied on every build
- Compiler uses `-Werror` — warnings are treated as errors
- **ErrorProne** runs static analysis on every compile
- Failing ErrorProne or formatting checks breaks the build
