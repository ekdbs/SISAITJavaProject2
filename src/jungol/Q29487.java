package jungol;

import java.util.Scanner;

public class Q29487 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String str1 = sc.next();
        String str2 = sc.next();

        System.out.printf("%s", str1.equals(str2) ? "SAME" : "DIFFERENT");
    }
}
