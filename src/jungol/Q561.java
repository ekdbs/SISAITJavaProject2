package jungol;

import java.util.Scanner;

public class Q561 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];

        for(int i = 0;  i < 10; i++){
            arr[i] = sc.nextInt();
        }
        int min = 10000, max = 0;
        for(int v : arr){
            if(v < 100){
                if(v > max){
                    max = v;
                }
            }
        }

        if(max == 0) max = 100;


        for(int v : arr){
            if(v >= 100){
                if(v < min){
                    min = v;
                }
            }
        }
        if(min == 10000) min = 100;
        System.out.print(max + " " + min);
    }
}
