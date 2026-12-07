package jungol;
import java.util.Scanner;

public class Q559 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        double[] score = {85.6, 79.5, 83.1, 80.0, 78.2, 75.0};

        int class1 = sc.nextInt();
        int class2 = sc.nextInt();
        double sum = score[class1-1] + score[class2-1];
        System.out.printf("%.1f", sum);
    }
}
