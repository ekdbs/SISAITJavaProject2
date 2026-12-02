package chap1;

public class BitLogicExample {
    public static void main(String[] args){
        System.out.println("45 & 25 = " + (45 & 25)); //0010 1101 & 0001 1001 -> 0000 1001(9)
        System.out.println("45 | 25 = " + (45 | 25)); //0010 1101 | 0001 1001 -> 0011 1101(61)
        System.out.println("45 ^ 25 = " + (45 ^ 25)); //0010 1101 ^ 0001 1001 -> 0011 0100(52)
        System.out.println("~45     = " + (~45)); //~0010 1101 -> 1101 0010()
    }
}
