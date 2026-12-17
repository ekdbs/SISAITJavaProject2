package chap4.p55;

public class Main {
    static void main() {
        //Auto Boxing
        Integer obj = 100;
        System.out.println("value : " + obj.intValue());

        //대입 시 자동 언박싱
        int value = obj;
        System.out.println("value : " +value);

        //연산 시 자동 언박싱
        int result = obj + 100;
        System.out.println("result : " +  result);
    }
}
