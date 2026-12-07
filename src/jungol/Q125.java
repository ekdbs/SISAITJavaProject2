package jungol;
import java.util.Scanner;

public class Q125 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int i = 1;
        while(true){
            if (i != num) {
                System.out.print(i + " ");
                i++;
                continue;
            }
            if(i == num){
                System.out.print(i);
                break;
            }
        }
    }
}
