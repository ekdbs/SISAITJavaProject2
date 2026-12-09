package jungol;
import java.util.Scanner;

public class Q31855 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 코드를 작성하시오.
        int n = sc.nextInt();
        printSquare(n);
    }

    static void printSquare(int n){
        int[] rec = new int[n*n];

        int num = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n;j++){
                rec[i] = ++num;
                System.out.print(rec[i] + " ");
            }
            System.out.println();
        }

//        for(int i = 0; i < (rec.length) + 1; i++){
//            rec[i] = i + 1;
//            System.out.print(rec[i]+" ");
//            if(i%n == n-1){
//                System.out.println();
//            }
//            if(i == n*n-1){
//                break;
//            }
//        }
    }
}

