package chap1;

import java.math.BigDecimal;

public class AccuracyExample2 {
    static void main() {
        int apple = 1;
        int totalPieces = apple * 10;
        int number = 7;
        int temp = totalPieces - number;
        System.out.println(temp / 10.0);

        BigDecimal piece = new BigDecimal("0.1"); //BigDecimal 객체 생성
        BigDecimal used = piece.multiply(BigDecimal.valueOf(number));
        System.out.println(BigDecimal.ONE.subtract(used));
    }
}
