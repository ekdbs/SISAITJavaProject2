package chap1;

public class ArithmeticExample {
    public static void main(String[] args){
        byte a = 10;
        int b = 5;
        int c = 7;
        double d = 4.8;

        byte result1 = (byte)(a+b);
        double result2 = c+d;
        int result3 = (int)(c+d); //11

        System.out.println(result1);
        System.out.println(result2);
    }
}
