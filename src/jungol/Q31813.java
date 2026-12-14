package jungol;

import java.util.Scanner;

public class Q31813 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        String result1 = "";
        String result2 = "";

        System.out.println(a + ">" + b + " --- " + (a>b));
        System.out.println(a + "<" + b + " --- " + (a<b));
        System.out.println(a + ">=" + b + " --- " + (a>=b));
        System.out.println(a + "<=" + b + " --- " + (a<=b));
    }
}
