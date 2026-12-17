package jungol;

import java.util.Scanner;

public class Q152 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int oddSum = 0;

        for(int i = 0; i < 10; i++){
            int num = sc.nextInt();

            if(i % 2 == 1) {
                sum += num;
            }else{
                oddSum +=num;
            }
        }

        System.out.println("odd : " + oddSum);
        System.out.println("even : " + sum);
    }
}
