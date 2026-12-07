package jungol;
import java.util.Scanner;

public class Q572{
    static void main() {
        Scanner sc = new Scanner(System.in);
        Circle cir = new Circle();


        int r = sc.nextInt();
        double result = cir.circleArea(r);
        System.out.printf("%.2f",result);
    }
}

class Circle{
    int r;
    final double pi = 3.14;

    double circleArea(int r){
        double area = r*r*pi;
        return area;
    }

}
