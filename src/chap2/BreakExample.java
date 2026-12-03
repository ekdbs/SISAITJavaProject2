package chap2;

public class BreakExample {
    static void main() {
        int i = 1;

        while(true){
            System.out.println(i);
            if(i==6) break;
            i = i + 1;
        }
    }
}
