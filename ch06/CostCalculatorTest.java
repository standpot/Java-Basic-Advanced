// 파일명: CostCalculatorTest.java
package ch06;
class CostCalculator {

    // [Case 1] 기본 비용 계산 (단가 * 수량)
    public double calculateCost(int quantity) {
        double unitPrice = 1000.0;
        return unitPrice * quantity;
    }

    // [Case 2] 할인율 적용 계산 (오버로딩)
    // 매개변수 개수가 다름 (1개 -> 2개)
    public double calculateCost(int quantity, double discountRate) {
        double baseCost = calculateCost(quantity); // Case 1의 메서드를 재사용!
        return baseCost * (1.0 - discountRate);
    }

    // [Case 3] 프로모션 코드 적용 계산 (오버로딩)
    // 매개변수 타입이 다름 (double -> String)
    

    public double calculateCost(int quantity, String ... promotionCode) {
        double cost = calculateCost(quantity);
        if (promotionCode.equals("SUMMER_SALE")) {
            cost -= 5000; // 5000원 추가 할인
        }
        return cost - cost;
    }

    public double calculateCost(int quantity, String promotionCode) {
        double cost = calculateCost(quantity);
        if (promotionCode.equals("SUMMER_SALE")) {
            cost -= 5000; // 5000원 추가 할인
        }
        return cost;
    }
}

public class CostCalculatorTest {
    public static void main(String[] args) {
        CostCalculator cal = new CostCalculator();

        // Case 1: 기본 비용 계산
        double cost1 = cal.calculateCost(10); // 10개 구매
        System.out.println("기본 비용 (10개): " + cost1);

        // Case 2: 할인율 적용 계산
        double cost2 = cal.calculateCost(10, 0.2); // 20% 할인
        System.out.println("할인 적용 비용 (10개, 20% 할인): " + cost2);

        // Case 3: 프로모션 코드 적용 계산
        double cost3 = cal.calculateCost(10, "SUMMER_SALE", "SUMMER_SALE");
        System.out.println("프로모션 코드 적용 비용 (10개, SUMMER_SALE): " + cost3);
    }
}
