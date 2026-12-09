package jungol.Quiz;

import java.util.Scanner;

class Student {
    private String name;
    private String id;

    public Student(String name, String id){
        this.name = name;
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public String getId(){
        return id;
    }
}

public class Quiz1208 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Student[] std = new Student[3];

        for(int i = 0; i < 3; i++){
            System.out.print("이름 : ");
            String name = sc.next();
            System.out.print("학번 : ");
            String id = sc.next();

            std[i] = new Student(name, id);
        }
        for(int i = 0; i < 3; i++){
            System.out.println("[ " + std[i].getName() + ", " + std[i].getId() + " ]");
        }

    }
}