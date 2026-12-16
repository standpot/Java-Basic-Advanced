public class FormatEx {
    public static void main(String[] args) {
        String server = "US-East";
        double responseTime = 120.4567;
        int violationCount = 3;

        System.out.println("=== 시스템 모니터링 리포트 ===");
        
        // 1. 기본 println (지저분함)
        System.out.println("서버: " + server + ", 응답: " + responseTime + "ms");

        // 2. printf 활용 (깔끔한 정렬)
        // %-10s: 10칸 확보 후 왼쪽 정렬(-)
        // %8.2f: 총 8칸 확보(소수점 포함) 후 소수점 아래 2자리 출력
        System.out.printf("서버: %-10s | 응답: %8.2fms %n", server, responseTime);
        System.out.printf("SLA 위반 횟수: %d회%n", violationCount);

        // 3. String.format 활용 (메시지 변수화)
        String alertMsg = String.format("[ALERT] %s 서버 지연 시간: %.1fms", server, responseTime);
        System.out.println(alertMsg);
    }
}
