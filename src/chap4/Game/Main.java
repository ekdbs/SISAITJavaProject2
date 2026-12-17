//package chap4.Game;
//
//import java.util.Arrays;
//import java.util.Random;
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        Random random = new Random();
//        int[] answer = new int[3];
//        int[] num = new int[3];
//        int strike = 0;
//        int ball = 0;
//
//        for(int i = 0; i < answer.length; i++){
//            answer[i] = random.nextInt(9) + 1;
//            for(int j = 0; j < i; j++){
//                if(answer[i] == answer[j]){
//                    i--;
//                }
//            }
//            System.out.print(answer[i] + " ");
//        }
//        System.out.println();
//
////        while(true){
////            strike = 0;
////            ball = 0;
////            for(int i = 0; i < num.length; i++){
////                for(int j = 0; j < num.length; j++){
////                    if(num[i] == answer[j]){
////                        strike++;
////                    }else{
////                        ball++;
////                    }
////                }
////            }
////        }
//}
