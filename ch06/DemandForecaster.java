package ch06;

public class DemandForecaster {

    // [메서드 1] 예측 수행 (값을 반환함)
    // Input: 지난달 실제 수요, 지난달 예측 수요, 평활 상수(alpha)
    // Output: 이번 달 예측 수요 (double)
    double predictNext(int actual, double forecast, double alpha) {
        // 지수평활법 공식: Ft = F{t-1} + alpha * (A{t-1} - F{t-1})
        double result = forecast + alpha * (actual - forecast);
        return result; // 결과를 호출한 쪽으로 던져준다.
    }

    // [메서드 2] 리포트 출력 (반환값이 없음 - void)
    void printReport(int month, double predictedValue) {
        System.out.println("[" + month + "월] 수요 예측 보고서");
        System.out.println("예측된 주문량: " + String.format("%.2f", predictedValue) + "개");
        System.out.println("---------------------------");
    }
}