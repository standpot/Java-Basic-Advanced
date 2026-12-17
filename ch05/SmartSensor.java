package ch05;

public class SmartSensor {
    // [필드] 객체의 상태(State) - 엔지니어링 파라미터
    String sensorId; // 센서 고유 ID (예: "TEMP-001")
    String location; // 설치 위치 (예: "Zone A")
    double currentTemp; // 현재 측정 온도
    boolean isActive; // 가동 여부 (On/Off)

    // [메서드] 객체의 기능(Behavior) - 제어 및 대이터 처리

    // 1. 온도를 측정하는 기능 (DAQ 시뮬레이션)
    void measure() {
        // 실제 하드웨어라면 센서 드라이버를 호출하겠지만, 여기서는 난수로 시뮬레이션
        // 20.0 ~ 25.0 사이의 랜덤한 값 생성
        currentTemp = 20.0 + (Math.random() * 5.0);
        System.out.println("[" + sensorId + "] 데이터 수집 완료: " + String.format("%.2f", currentTemp));
    }

    // 2. 센서 정보를 모니터링하는 기능
    void showStatus() {
        System.out.println("=== Sensor Status Report ===");
        System.out.println("ID: " + sensorId);
        System.out.println("Location: " + location);
        System.out.println("Active: " + isActive);
    }
}
