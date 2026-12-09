package jungol.Q31787;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        Player[] player = new Player[t];

        for(int test = 0; test < t; test++){
            String name = sc.next();
            int level = sc.nextInt();
            int health = sc.nextInt();
            player[test] = new Player(name, level, health);
//            System.out.println(player[test].getName() + " " + player[test].getLevel() + " " + player[test].getHealth());
        }
        for(int i = 0; i < t; i++){
            System.out.println(player[i].getName() + " " + player[i].getLevel() + " " + player[i].getHealth());
        }
    }
}
