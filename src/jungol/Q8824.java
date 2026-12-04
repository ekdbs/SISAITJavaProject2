package jungol;

import java.util.Scanner;

public class Q8824 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int height = sc.nextInt();
        double weight = sc.nextDouble();
        String name = sc.next();

        System.out.printf("Height = %d\n", height);
        System.out.printf("Weight = %.1f\n", weight);
        System.out.printf("Name = %s\n", name);
    }
}
