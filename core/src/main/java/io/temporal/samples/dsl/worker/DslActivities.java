package io.temporal.samples.dsl.worker;

import io.temporal.activity.ActivityInterface;
import java.util.Map;

@ActivityInterface
public interface DslActivities {
  Map<String, Object> createAmlProcess(Map<String, Object> input);

  Map<String, Object> getUserInformation(Map<String, Object> input);

  Map<String, Object> getPaymentInformation(Map<String, Object> input);

  Map<String, Object> checkBlackListUsaOfac(Map<String, Object> input);

  Map<String, Object> checkBlackListUkOfsi(Map<String, Object> input);

  Map<String, Object> checkPaymentSumsub(Map<String, Object> input);

  Map<String, Object> aggregateAmlResult(Map<String, Object> input);

  Map<String, Object> logAmlReport(Map<String, Object> input);
}
