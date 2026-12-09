package jungol;
import java.util.Scanner;

public class Q31846 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        a = a + 100;
        b = b % 10;

        System.out.println(a + " " + b);
    }
}
