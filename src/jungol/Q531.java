package jungol;

import java.util.Scanner;

public class Q531 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double weight = sc.nextDouble();

        if(weight > 88.45){
            System.out.println("Heavyweight");
        }else if(weight > 72.57 && weight <= 88.45){
            System.out.println("Cruiserweight");
        }else if(weight > 61.23 && weight <= 72.57){
            System.out.println("Middleweight");
        }else if(weight > 50.80 && weight <= 61.23){
            System.out.println("Lightweight");
        }else if(weight <= 50.80){
            System.out.println("Flyweight");
        }
    }
}
