// package ch03;

public class ifEX {
    public static void main(String[] args){
        int operationMode = 1;

        switch (operationMode) {
            case 1:
                System.out.println("Mode: Manual Operation");
            case 2:
                System.out.println("Mode: Auto Pilot");
                break;
            default:
                System.out.println("Mode: Maintenance");
        }
    }
}

// break를 넣지 않으면 그 뒤에 있는 조건중 부합하는 거나 default를 실행

// Java에서 ==는 내용물이 같은지가 아니라 메모리상의 주소가 같은지를 비교하기 때문에, 문자열의 내용이 같은지
// 비교하려면 반드시 .equals() 메서드를 사용해야 한다.
