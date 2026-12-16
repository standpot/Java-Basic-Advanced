public class FloatErrorEx {
    public static void main(String[] args){
        double amount1 = 0.1;
        double amount2 = 0.2;

        // 우리가 기대하는 값: 0.3
        // 실제 출력되는 값: 0.3000000000004
        System.out.println("0.1 + 0.2 = " + (amount1 + amount2));

        if ((amount1 + amount2) == 0.3){
            System.out.println("결과가 정확합니다.");
        } else {
            System.out.println("오차가 발생하여 0.3과 다릅니다!");
        }
    }
}
