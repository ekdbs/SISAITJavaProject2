package baekjoon;

import java.util.Scanner;

public class Q4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }

        for(int j = 0; j < arr.length; j++){
            if(arr[j] < x){
                System.out.print(arr[j] + " ");
            }
        }
    }
}
