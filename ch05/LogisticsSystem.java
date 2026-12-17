package ch05;
import java.util.Scanner;

public class LogisticsSystem {
    public static void main(String[] args) {
        // 1. 노트북 상품 객체 생성 (Electronics Zone)
        Product laptop = new Product();
        laptop.name = "게이밍 노트북 Model-X";
        laptop.sku = "ELEC-001";
        laptop.price = 1500000;
        laptop.stockQuantity = 10; // 초기 재고 10개

        // 2. 마우스 상품 객체 생성 (Accessories Zone)
        Product mouse = new Product();
        mouse.name = "무선 마우스 Pro";
        mouse.sku = "ACC-099";
        mouse.price = 50000;
        mouse.stockQuantity = 50; // 초기 재고 50개

        // --- 시뮬레이션 시작 ---

        // 시나리오 A: 노트북 5대 추가 입고
        laptop.addStock(5);

        // 시나리오 B: 마우스 대량 주문 발생 (60개 주문) -> 재고 부족 예상
        mouse.sellProduct(60);

        // 시나리오 C: 마우스 정상 주문 (10개)
        mouse.sellProduct(10);

        // 3. 최종 재고 현황 리포트 출력
        System.out.println("\n[일일 재고 마감 리포트]");
        laptop.showInfo();
        mouse.showInfo();
        mouse.returnProduct(3);
        mouse.returnProduct(-2);
        laptop.addStock(-5);
        mouse.sellProduct(-10);
        laptop.addStock(0);
    }
}