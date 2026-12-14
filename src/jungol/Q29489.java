package jungol;

import java.util.Scanner;

public class Q29489 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        for(int i = 0; i < str.length(); i++){
//            str = str.substring(i, str.length());
//            System.out.println(str);
            System.out.println(str.substring(i, str.length()));
        }
    }
}