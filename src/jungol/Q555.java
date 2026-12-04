package jungol;

import java.util.Scanner;

public class Q555 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char[] ch = new char[10];

        for(int i = 0; i < 10; i++) {
//            String str = sc.next();
//            char character = str.charAt(0);
            char character = sc.next().charAt(0);
            ch[i] = character;

        }
        System.out.print(ch);
    }
}
