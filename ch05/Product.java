package ch05;

public class Product {
    // [필드] 상품의 속성 (State)
    String name;         // 상품명
    String sku;          // SKU (재고 관리 단위)
    int price;           // 단가
    int stockQuantity;   // 현재 재고 수량

    // [메서드] 상품의 기능 (Behavior)

    // 1. 입고(Inbound) 메서드: 재고를 추가한다.
    void addStock(int amount) {
        if (amount >= 1) {
            stockQuantity += amount;
            System.out.println("[" + name + "] " + amount + "개 입고 완료. (현재 재고: " + stockQuantity + ")");
        } else {
            System.out.println("입고 실패: 입고 수량은 1개 이상이어야 합니다.");
        }
    }

    // 2. 출고(Outbound) 메서드: 재고를 차감한다.
    void sellProduct(int amount) {
        if (amount >= 1) {
            if (stockQuantity >= amount) {
                stockQuantity -= amount;
                System.out.println("[" + name + "] " + amount + "개 출고 완료. (현재 재고: " + stockQuantity + ")");
            } else {
                System.out.println(" 출고 실패: [" + name + "] 재고가 부족합니다. (요청: " + amount + ", 현재: " + stockQuantity + ")");
            }
        } else {
            System.out.println("출고 실패: 출고 수량은 1개 이상이어야 합니다.");
        }
    }

    // 3. 반품 메서드
    void returnProduct(int amount) {
        if (amount <= 0) {
            System.out.println("반품 실패: 올바르지 않은 수량입니다.");
        } else {
            stockQuantity += amount;
            System.out.println("[" + name + "] " + amount + "개 반품 완료. (현재 재고: " + stockQuantity + ")");
        }
    }

    // 4. 재고 정보 및 자산 가치 출력 메서드
    void showInfo() {
        int totalValue = price * stockQuantity; // 현재 재고의 총 가치
        System.out.println("=== 상품 정보 (SKU: " + sku + ") ===");
        System.out.println("상품명: " + name);
        System.out.println("단가: " + price + "원");
        System.out.println("재고: " + stockQuantity + "개");
        System.out.println("총 자산 가치: " + totalValue + "원");
        System.out.println("------------------------------");
    }
}
