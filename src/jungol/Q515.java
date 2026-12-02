package jungol;

import java.util.Scanner;

public class Q515 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // int a = 0;
        // int b = 0;
        int a = sc.nextInt();
        // if(num1 >= 1 && num1 =< 500){
        //     a = num1;
        // }
        int b = sc.nextInt();
        // if(num2 < num1){
        //     b = num2;
        // }
        System.out.printf("%d * %d = %d\n", a, b, a*b);
        System.out.printf("%d / %d = %d", a, b, a/b);
    }
}
