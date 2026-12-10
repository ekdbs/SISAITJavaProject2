package jungol;
import java.util.Scanner;

public class Q557 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String[] arr = new String[10];

        for(int i = 0; i < 10; i++){
            arr[i] = sc.next();

            if(i == 0 || i == 3 || i == 6){
                System.out.print(arr[i] + " ");
            }
        }
    }
}
