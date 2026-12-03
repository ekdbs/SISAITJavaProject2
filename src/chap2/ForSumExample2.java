package chap2;
import java.util.Scanner;

public class ForSumExample2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자 입력 : ");
        int inp = sc.nextInt();
        int sum = 0;

        for(int i=1; i<=inp; i++){
            sum += i;
        }

        System.out.println("sum = " + sum);
    }
}
