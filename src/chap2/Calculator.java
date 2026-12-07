package chap2;

public class Calculator {
    int plus(int x, int y){
        int result = x + y;
        return result;
    }

    double plus(double x, double y){
        double result = x + y;
        return result;
    }

    void execute(){
        int result = plus(5, 9);
        System.out.println("result : " + result);
    }

    public static void main(String[] args){
        Calculator myCal = new Calculator();
        int res1 = myCal.plus(5, 10);
        double res2 = myCal.plus(10.5, 20.3);
        myCal.execute();

        System.out.println(res1);
        System.out.println(res2);
    }
}
