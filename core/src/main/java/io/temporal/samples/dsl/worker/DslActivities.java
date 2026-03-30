package io.temporal.samples.dsl.worker;

import io.temporal.activity.ActivityInterface;
import java.util.Map;

@ActivityInterface
public interface DslActivities {
  Map<String, Object> createPayment(Map<String, Object> input);

  Map<String, Object> validatePayment(Map<String, Object> input);

  Map<String, Object> feeModule(Map<String, Object> input);

  Map<String, Object> processAml(Map<String, Object> input);
}
