package jungol;

import java.util.Scanner;

public class Q31811 {
    public static void main(){
        Scanner sc = new Scanner(System.in);
        String gender = sc.next();
        int age = sc.nextInt();

        if(gender.equals("M")){
            String isMan = (age >= 18) ? "MAN" : "BOY";
            System.out.println(isMan);
        }else{
            String isWoman = (age >= 18) ? "WOMAN" : "GIRL";
            System.out.println(isWoman);
        }
    }
}
