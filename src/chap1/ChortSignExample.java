package chap1;

public class ChortSignExample {
    public static void main(String[] args){
        short s = 100;
//        short result = -s; //incompatible types: possible lossy conversion from int to short
        int result2 = -s;

        System.out.println(s);
        System.out.println(result2);
    }
}
