package jungol;

public class Q {
    static void main() {
        String num_str = "123456789";
        int answer = 0;
        int len = num_str.length();
        char[] chArr = num_str.toCharArray();

        for (int i = 0; i < len; i++) {
            answer = answer + (chArr[i] - '0');
        }

        System.out.println(answer);
    }

}
