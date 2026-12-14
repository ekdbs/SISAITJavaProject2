package chap4.p39;

public class Main {
    static void main() {
        int i = 19;
        double d = 10.8;
        boolean b = true;

        String str1 = String.valueOf(i);
        String str2 = String.valueOf(d);
        String str3 = String.valueOf(b);

        System.out.println(str1);
        System.out.println(str2);
        System.out.println(str3);
        System.out.println(str1 + str2 + str3);
    }
}
