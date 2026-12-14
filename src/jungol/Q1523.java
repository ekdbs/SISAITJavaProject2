package jungol;
import java.util.Scanner;

public class Q1523 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Q = sc.nextInt();
        if(N > 100 || N < 0 || Q < 0 || Q > 3){
            System.out.println("INPUT ERROR!");
        }else if(Q == 1){
            for(int i = 1; i < N+1; i++){
                for(int j = 0; j < i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }else if(Q == 2){
            for(int i = 0; i < N; i++){
                for(int j = N; j > i; j--){
                    System.out.print("*");
                }
                System.out.println();
            }
        }else if(Q == 3){
            for(int i = 0; i < N; i++){
                for(int k = 0; k <N-i-1; k++){
                    System.out.print(" ");
                }
                for(int j = 0; j <= i; j++){
                    System.out.print("*");
                }
                for(int j = 1; j <= i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}
