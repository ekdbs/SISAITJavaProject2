package chap2;

import javax.print.DocFlavor;

public class StringEqualsExample {
    public static void main(String[] args){
        String strVar1 = "SISA-IT";
        String strVar2 = "SISA-IT";

        if(strVar1 == strVar2){
            System.out.println("참조가 같음");
        }else{
            System.out.println("참조가 다름");
        }

        if(strVar1.equals(strVar2)){
            System.out.println("두 문자열이 같음");
        }

//        strVar2 = "sisait";
//        System.out.println(strVar1);

        String strVar3 = new String("SISA-IT");
        String strVar4 = new String("SISA-IT");

        if(strVar3 == strVar4){
            System.out.println("참조가 같음");
        }else{
            System.out.println("참조가 다름");
        }

        if(strVar3.equals(strVar4)) System.out.println("두 문자열이 같음");

        System.out.println(System.identityHashCode(strVar1));
        System.out.println(System.identityHashCode(strVar2));
        System.out.println(System.identityHashCode(strVar3));
        System.out.println(System.identityHashCode(strVar4));
    }
}
