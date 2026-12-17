package ch05;

public class FactoryMain {
    public static void main(String[] args) {
        // 1. 객체 생성
        SmartSensor sensor1 = new SmartSensor();
        
        // 2. 필드(상태) 설정: 점(.)을 찍고 접근한다.
        sensor1.sensorId = "TEMP-001";
        sensor1.location = "Zone A";
        sensor1.isActive = true;

        // 3. 메서드(행동) 실행
        sensor1.measure(); // 온도 측정 메서드 호풀
        sensor1.showStatus(); // 상태 출력 메서드 호출
    }
}
