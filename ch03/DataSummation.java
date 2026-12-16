public class DataSummation {
    public static void main(String[] args){
        // 5개의 시점(Time Step)에 대한 센거 관측값
        double[] sensorData = {10.5, 12.1, 11.8, 13.2, 12.5};
        double sum = 0.0;

        // 배열의 길이(length)만큼 반복하며 데이터 누적
        for (int i = 0; i < sensorData.length; i++) {
            sum += sensorData[i];
            // 각 시점까지의 누적값 출력 (지버깅용)
            System.out.println((i + 1) + "번째 데이터 누적 중: " + sum);
        }
        
        double average = sum / sensorData.length;
        System.out.println("전체 구간 평균값: " + average);
    }
}
 // for(;;) 는 무한반복 코드
 
 /*
 double[] latencies = {0.12, 0.45, 0.08, 0.99}
 
 //latencies 배열 안에 있는 각 요소 (value)에 대하여
 for (double value : latencies) {
    if (value > 0.5) {
        System.out.println("통신 지연 경고: " + value + "sec");
    }
 }
 */