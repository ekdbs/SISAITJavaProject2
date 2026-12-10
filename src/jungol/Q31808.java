package jungol;

import java.util.Scanner;

public class Q31808 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double fNum1 = sc.nextDouble();
        double fNum2 = sc.nextDouble();
        char str = sc.next().charAt(0);

        System.out.printf("%.2f\n%.2f\n%s", fNum1, fNum2, str);
    }
}
