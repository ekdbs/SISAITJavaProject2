package jungol;
import java.util.Scanner;

public class Q29491 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int location = str.indexOf("@");
//        System.out.println(str.indexOf("@"));
//        System.out.println(str.substring(0, 1));
        if(location == 0 || location == str.length()-1){
            System.out.println("NO");
        }else{
            System.out.println("YES");
        }

    }
}
