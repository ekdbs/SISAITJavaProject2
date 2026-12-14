package jungol;

import java.util.Scanner;

public class Q31831 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        double result = power(a, b);
        System.out.printf("%.0f%n", result);
    }

    static double power(int a, int b){
        double result = a;
        if (b == 0) {
//            System.out.println(1);
            return 1;
        }
        for(int i = 1; i < b; i++){
            result *= a;
        }
//        System.out.printf("%.0f%n", result);
        return result;
    }
}
