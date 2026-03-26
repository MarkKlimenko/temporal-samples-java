package io.temporal.samples.dsl.worker;

import java.util.Map;
import java.util.concurrent.TimeUnit;

public class DslActivitiesImpl implements DslActivities {
  @Override
  public Map<String, Object> one(Map<String, Object> input) {
    sleep(1);
    return Map.of("oneResult", "Activity one done TEST... + " + input);
  }

  @Override
  public Map<String, Object> two(Map<String, Object> input) {
    sleep(1);
    return Map.of("twoResult", "Activity one done TEST... + " + input);
  }

  @Override
  public Map<String, Object> three(Map<String, Object> input) {
    sleep(1);
    return Map.of("threeResult", "Activity one done TEST... + " + input);
  }

  @Override
  public Map<String, Object> four(Map<String, Object> input) {
    sleep(1);
    return Map.of("fourResult", "Activity one done TEST... + " + input);
  }

  private void sleep(int seconds) {
    try {
      Thread.sleep(TimeUnit.SECONDS.toMillis(seconds));
    } catch (InterruptedException ee) {
      // Empty
    }
  }
}
