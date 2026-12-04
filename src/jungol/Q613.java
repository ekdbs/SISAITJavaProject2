package jungol;

import java.util.Scanner;

public class Q613 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Student std = new Student();

        std.setName(sc.next());
        std.setScool(sc.next());
        std.setGrade(sc.nextInt());

        System.out.println("Name : " + std.name);
        System.out.println("School : " + std.school);
        System.out.println("Grade : " + std.grade);

    }
}

class Student{
    String name;
    String school;
    int grade;

    public void setName(String name){
        this.name = name;
    }
    public void setScool(String school){
        this.school = school;
    }
    public void setGrade(int grade){
        this.grade = grade;
    }

    public String getName(){
        return name;
    }
    public String getSchool(){
        return school;
    }
    public int getGrade(){
        return grade;
    }
}