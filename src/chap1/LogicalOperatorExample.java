package chap1;

public class LogicalOperatorExample {
    public static void main(String[] args){
        int score = 85;
        boolean pass = score >= 60 && score <= 100; //true
        boolean grade = score>=90 || score == 85; //true

        System.out.println("&& : " + pass); //true
        System.out.println("|| : " + grade); //true
        System.out.println("^  : " + (true ^ true)); //false
        System.out.println("!  : " + !pass); //flase

        int n = 0;
        boolean r = (n != 0) && (10 / n > 1); //false
        System.out.println("short-circuit : " + r);
    }
}
