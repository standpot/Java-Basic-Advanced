package ch06;

public class PlanningSystem {
    public static void main(String[] args) {
        DemandForecaster forecaster = new DemandForecaster();

        int lastActual = 100;    // 지난달 실제 판매량
        double lastFcst = 90.0;  // 지난달 예측량
        double alpha = 0.3;      // 가중치

        // 1. 메서드 호출 및 결과 받기
        // predictNext가 던져준 값을 newForecast 변수에 받는다.
        double newForecast = forecaster.predictNext(lastActual, lastFcst, alpha);

        // 2. 리포트 출력 메서드 호출 (돌려받는 값 없음)
        forecaster.printReport(5, newForecast);
    }
}