package chap2;

public class AdvForExample {
    static void main() {
        int[] scores = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        int sum = 0;
        for(int s : scores){
            sum += s;
        }

        System.out.println("sum : " + sum);

        int sum2 = 0;
        for(int i = 0; i < scores.length; i++){
            sum2 += scores[i];
        }
        System.out.println("sum2 : "+ sum2);
    }
}
