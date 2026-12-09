package jungol;
import java.util.Scanner;

public class Q29485{
    public static void main(){
        Scanner sc = new Scanner(System.in);

        String[] strArr = new String[5];
        for(int i = 0; i < 5; i++){
            strArr[i] = sc.next();
        }
        for(int i = 0; i < 5; i++){
            if(strArr[i].substring(0, 1).equals("A") || strArr[i].substring(0, 1).equals("a")){
                System.out.println(strArr[i]);
            }
        }
    }
}