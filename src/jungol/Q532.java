package jungol;
import java.util.Scanner;

public class Q532 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        double fNum1 = sc.nextDouble();
        double fNum2 = sc.nextDouble();

        if(fNum1 > 4.0 && fNum2 > 4.0){
            System.out.println("A");
        }else if(fNum1 > 3.0 && fNum2 > 3.0){
            System.out.println("B");
        }else{
            System.out.println("C");
        }
    }
}
