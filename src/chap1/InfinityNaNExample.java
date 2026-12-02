package chap1;

public class InfinityNaNExample {
    static void main() {
        int x = 5;
        double y = 0.0;

        double z1 = x / y;
        double z2 = x % y;

        System.out.println(z1);
        System.out.println(Double.isFinite(z1));
        System.out.println(z2);
        System.out.println(Double.isNaN(z2));
        System.out.println(z1 + 2);
        System.out.println(x / 0);
    }
}
