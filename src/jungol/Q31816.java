package jungol;

import java.util.Scanner;

public class Q31816 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int num = 0;
        double avg = 0;
        int cnt = 0;

        while(true){
            num = sc.nextInt();
            if(num > 100 || num < 0){
                break;
            }
            sum += num;
            cnt++;
        }
        avg = (double)sum / cnt;

        System.out.println("sum : " + sum);
        System.out.printf("avg : %.1f", avg);

    }
}
