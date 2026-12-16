package ch03;
import java.util.Scanner; // 1. Scanner 클래스 임포트

public class ScannerEx {
    public static void main(String[] args){
        // 2. Scanner 객체 생성 (키보드 입력 대기)
        Scanner sc = new Scanner(System.in);

        System.out.println("=== 공정 파라미터 입력 시스템 ===");
        
        // 3. 정수형 데이터 입력
        System.out.print("현재 가동 중인 라인 번호를 입력하세요: ");
        int lineNum = sc.nextInt();

        // 4. 실수형 데이터 입력
        System.out.print("측정된 공정 온도(℃)를 입력하세요: ");
        double temperature = sc.nextDouble();

        // 5. 문자열 데이터 입력
        System.out.print("현장 책임자 성명을 입력하세요: ");
        String engineerName = sc.next();

        System.out.println("---------------------------------");
        System.out.println("[데이터 입력 완료]");
        System.out.printf("책임자: %s %n", engineerName);
        System.out.printf("%d번 라인 현재 온도: %.1f ℃ %n", lineNum, temperature);
        
        // 6. 사용이 끝난 자원은 닫아주는 것이 원칙이다.
        sc.close();
    }
}
