package jungol;
import java.util.Scanner;

public class Q539 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int num = 0;
        int sum = 0;
        int cnt = 0;
        double avg = 0;

        while(true){
            num = sc.nextInt();
            sum += num;
            cnt++;

            if(num >= 100 ) break;
        }
        avg = (double) sum /cnt;

        System.out.printf("%d \n %.1f",sum, avg);
    }
}
