package jungol;
import java.util.Scanner;

public class Q26183 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        for(int i = 0; ;i++){
            int inp = sc.nextInt();

            if(inp == 0) break;

            if(inp > 0) System.out.println("Positive");
            else System.out.println("Negative");


        }
    }
}
