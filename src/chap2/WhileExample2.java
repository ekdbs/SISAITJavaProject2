package chap2;

public class WhileExample2 {
    static void main() {
        int i = 1;
        while(i <= 10){
            System.out.println(i);
            i++;

            if(i == 5) break;
        }
    }
}
