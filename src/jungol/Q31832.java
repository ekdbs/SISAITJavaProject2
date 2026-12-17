package jungol;

import java.util.Scanner;

public class Q31832 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        String op = sc.next();
        int b = sc.nextInt();


        int result = calculate(a, op, b);
        System.out.println(a + " " + op + " " + b + " = " + result);

    }

    static int calculate(int a, String op, int b){
        if(op.equals("+")){
            return a + b;
        }else if(op.equals("-")){
            return a - b;
        }else if(op.equals("*")){
            return a * b;
        }else if(op.equals("/")){
            return a / b;
        }else{
            return 0;
        }
    }
}
