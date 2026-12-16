import java.util.Scanner;

public class MenuExample {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int choice;

        do { // 1. 조건이 참인 동안 반복 실행될 코드 (최소 1회 보장)
            System.out.println("\n--- 간단한 메뉴 ---");
            System.out.println("1. 설비 상태 확인");
            System.out.println("2. 데이터 로깅 시작");
            System.out.println("0. 프로그램 종료");
            System.out.println("선택: ");

            choice = scanner.nextInt(); // 사용자 입력 받기
            
            switch (choice) {
                case 1:
                    System.out.println("-> 설비 상태를 확인합니다.");
                    break;
                case 2:
                    System.out.println("-> 데이터 로깅을 시작합니다.");
                    break;
                case 0:
                    System.out.println("-> 프로그램을 종료합니다.");
                    break;
                default:
                    System.out.println("-> 잘못된 선택입니다. 다시 시도하세요.");
            }
        } while (choice != 0); // 2. 실행 후 조건을 검사 (세미콜론 (;) 필수)
    }
}