package ch04;
import java.util.Arrays;

public class MatrixComparison {
    public static void main(String[] args) {
        // 2차원 배열(행렬) 생성 및 초기화
        int[][] grid1 = {
            {255, 0, 0},
            {0, 255, 0},
            {0, 0, 255}
        };
        int[][] grid2 = {
            {255, 0, 0},
            {0, 255, 0},
            {0, 0, 255}
        };

        // 1. Arrays.equals() 사용 시 실패
        // false 출력 (내부 1차원 배열 객체들의 주소가 다르기 때문)
        System.out.println("Arrays.equals(grid1, grid2): " + Arrays.equals(grid1, grid2));

        // 2. Arrays.deepEquals() 사용 시 성공
        // true 출력 (깊은 단계까지 내려가서 모든 요소 값을 비교함)
        System.out.println("Arrays.deepEquals(grid1, grid2): " + Arrays.deepEquals(grid1, grid2));
    }
}

/*
1. "Arrays.equals()" 를 써야 할 때:
 - 1차원 배열의 값(내용물)이 순서까지 완전히 같은지 확인할 때
 - 정렬된 두 배열의 데이터 일이 여부를 확인할 때

2. "Arrays.deepEquals()" 를 써야 할 때:
 - 2차원 배열(행렬)이나 그 이상의 다차원 배열의 값을 비교할 때
 - 배열 안에 다른 배열 객체가 포함된 복합 구조를 비교할 때

 3. 절대 사용 금지:
 - arr1 == arr2 와 같은 비교 연산자 (데이터 내용이 아닌 메모리 주소값을 비교함)
 */
