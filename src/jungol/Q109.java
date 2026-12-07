package jungol;

import java.util.Scanner;

public class Q109 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] numArr = new int[3];
        int sum = 0;

        for(int i = 0; i < 3; i++){
            numArr[i] = sc.nextInt();
        }

        for(int i = 0; i<numArr.length; i++){
            sum += numArr[i];
//            System.out.print(numArr[i]+ " ");
        }
        System.out.println("sum = " + sum);
    }
}
