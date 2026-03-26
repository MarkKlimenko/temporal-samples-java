package io.temporal.samples.dsl.worker;

import io.temporal.activity.ActivityInterface;
import java.util.Map;

@ActivityInterface
public interface DslActivities {
  Map<String, Object> one(Map<String, Object> input);

  Map<String, Object> two(Map<String, Object> input);

  Map<String, Object> three(Map<String, Object> input);

  Map<String, Object> four(Map<String, Object> input);
}
