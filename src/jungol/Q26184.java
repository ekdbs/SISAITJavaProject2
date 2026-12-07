package jungol;
import java.util.Scanner;

public class Q26184 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();

        int pwd = 0;
        while(true){
            pwd = sc.nextInt();
            if(pwd == p) {
                System.out.println("Correct");
                break;
            }
            System.out.println("Wrong");
        }
    }
}
