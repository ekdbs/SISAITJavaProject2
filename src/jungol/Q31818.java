package jungol;
import java.util.Scanner;

public class Q31818 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.print("정수 10개 입력 : ");
        for(int i = 0; i < 10; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(arr.length);

        int tmp;

        for(int j = 0; j < arr.length - 1; j++){
            for(int i = 0; i < arr.length-1; i++){
                if(arr[i] > arr[i+1]){
                    tmp = arr[i+1];
                    arr[i+1] = arr[i];
                    arr[i] = tmp;
                }
                if(arr[i] < arr[i+1]){
                    continue;
                }
            }
        }

//        for(int i = 0; i < arr.length; i++){
//            System.out.print(arr[i] + " ");
//        }
        System.out.println(arr[0]);

    }
}
