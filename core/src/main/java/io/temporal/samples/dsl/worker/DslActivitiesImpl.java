package io.temporal.samples.dsl.worker;

import java.util.Map;
import java.util.concurrent.TimeUnit;

public class DslActivitiesImpl implements DslActivities {

    @Override
    public Map<String, Object> createAmlProcess(Map<String, Object> input) {
        sleep(2);
        return Map.of(
                "processStatus", "CREATED",
                "score", 0
        );
    }

    @Override
    public Map<String, Object> getUserInformation(Map<String, Object> input) {
        sleep(2);
        return Map.of(
                "userName", "TestName",
                "userSurname", "TestSurname");
    }

    @Override
    public Map<String, Object> getPaymentInformation(Map<String, Object> input) {
        sleep(2);
        return Map.of(
                "bic", "12345",
                "iban", "511143",
                "beneficiary", Map.of("name", "TestBenName", "surname", "TestBenSurname"));
    }

    @Override
    public Map<String, Object> checkBlackListUsaOfac(Map<String, Object> input) {
        sleep(2);
        return Map.of(
                "blackListUsaOfacResult", "GREEN",
                "scoreUsaOfac", 10,
                "score", (int) input.get("score") + 10
        );
    }

    @Override
    public Map<String, Object> checkBlackListUkOfsi(Map<String, Object> input) {
        sleep(2);
        return Map.of(
                "blackListUkOfsiResult", "YELLOW",
                "scoreUkOfsi", 40,
                "score", (int) input.get("score") + 40
        );
    }

    @Override
    public Map<String, Object> checkPaymentSumsub(Map<String, Object> input) {
        sleep(2);
        return Map.of(
                "paymentSumsubResult", "GREEN",
                "scorePaymentSumsub", 0,
                "score", (int) input.get("score") + 0
        );
    }

    @Override
    public Map<String, Object> aggregateAmlResult(Map<String, Object> input) {
        sleep(2);
        return Map.of(
                "aggregatedResult", "GREEN2-YELLOW",
                "aggregatedScore", input.get("score")
        );
    }

    @Override
    public Map<String, Object> logAmlReport(Map<String, Object> input) {
        sleep(2);
        return Map.of("report", "csv result of AML check");
    }

    private void sleep(int seconds) {
        try {
            Thread.sleep(TimeUnit.SECONDS.toMillis(seconds));
        } catch (InterruptedException ee) {
            // Empty
        }
    }
}
