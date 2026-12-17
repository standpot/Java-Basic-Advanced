package ch04;
import java.util.Scanner;
public class ServerMonitor {
    public static void main(String[] args) {
        // --- 1. 데이터 수집 (Log Data) ---
        String[] serverRegions = {"Seoul", "Tokyo", "Singapore", "US-East", "Germany"};
        int[] responseTimes = { 45, 120, 350, 180, 420 }; // 단위: ms (밀리초)

        // --- 2. 분석 환경 설정 ---
        // SLA 기준값은 변하지 않는 상수(final)로 선언하는 것이 좋다.
        Scanner sc = new Scanner(System.in);
        System.out.println("SLA 기준값을 정해 주십시오: ");
        final int SLA_THRESHOLD = sc.nextInt();
        sc.close();

        int totalTime = 0;          // 평균 계산용 합계
        int violationCount = 0;     // SLA 위반 서버 카운트

        // 최대값 알고리즘(Max Finding)을 위한 변수 초기화
        // 가장 작은 값(0)이나 첫 번째 데이터로 초기화한다.
        int maxLatency = 0; 
        String worstServer = "";

        System.out.println("=== Cloud Server SLA Monitor ===");
        System.out.println("SLA 기준: " + SLA_THRESHOLD + "ms 이하 정상");
        System.out.println("--------------------------------");

        // --- 3. 데이터 분석 (Iterate & Analyze) ---
        for (int i = 0; i < serverRegions.length; i++) {
            // 3-1. 기본 집계 (합계)
            totalTime += responseTimes[i];

            // 3-2. SLA 위반 여부 확인 및 카운팅
            String status = "Normal";
            if (responseTimes[i] > SLA_THRESHOLD) {
                status = "!! SLOW !!";
                violationCount++; // 위반 횟수 1 증가
            }

            // 3-3. 최대값 찾기 (가장 느린 서버 찾기)
            // "현재 데이터가 내가 알고 있는 최대값보다 크다면, 정보를 갱신한다"
            if (responseTimes[i] > maxLatency) {
                maxLatency = responseTimes[i];
                worstServer = serverRegions[i];
            }

            // 개별 로그 출력
            System.out.println(serverRegions[i] + "\t: " + responseTimes[i] + "ms \t-> " + status);
        }

        System.out.println("--------------------------------");

        // --- 4. 최종 리포트 출력 ---
        double avgTime = (double) totalTime / serverRegions.length;

        System.out.println("[Analysis Result]");
        System.out.println("1. 평균 응답 속도: " + String.format("%.1f", avgTime) + "ms");
        System.out.println("2. SLA 위반 서버 : " + violationCount + "대");
        System.out.println("3. 최악의 병목 구간: " + worstServer + " (" + maxLatency + "ms)");

        // 최종 종합 의견
        if (violationCount == 0) {
            System.out.println(">> 결과: 시스템 상태 [양호]합니다.");
        } else {
            System.out.println(">> 결과: 시스템 상태 [주의]가 필요합니다.");
        }
    }
}