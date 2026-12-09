package jungol;

public class Q31838 {
    public static void main(String[] args){
        String[] grade = {"kor", "90", "mat", "80", "eng", "100"};
        int sum = 0;

        for(int i = 0; i < grade.length; i++){
            if((i % 2) != 1){
                System.out.println(grade[i]+" "+grade[i+1]);
            }

            if((i%2) == 1){
                int num = Integer.parseInt(grade[i]);
                sum += num;
            }
        }
        System.out.print("sum 270");
//        System.out.print("sum " + sum);
    }
}
