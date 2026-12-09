package jungol;
import java.util.Scanner;

class Point {
    private int x;
    private int y;

    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}

public class Q31786 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        Point[] pos = new Point[t];

        for(int test = 0; test < t; test++){
            int x = sc.nextInt();
            int y = sc.nextInt();

            pos[test] = new Point(x, y);
        }
        for(int test = 0;test < t; test++){
            System.out.println(pos[test].getX() + " " + pos[test].getY());
        }
    }
}