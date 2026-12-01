package chap1;

public class IncDecExample {
    static void main() {
        int x = 5;
        int y = 8;
        int result1 = ++x + 10; //16, x = 6
        int result2 = y++ + 10; //18, y -> 9

        System.out.println("x : " + x); //6
        System.out.println("y : " + y); //9

        int z = ++x + y++; //7 + 9 z = 16 -> y = 10

        System.out.println("x : " + x); //7
        System.out.println("y : " + y); //10
        System.out.println("z : " + z); //16
        System.out.println("result1 : " + result1); //16
        System.out.println("result2 : " + result2); //18
    }
}
