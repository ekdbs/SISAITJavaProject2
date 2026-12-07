package chap3.p10;

public class Child extends Parent{
    public int ChildNo;

    Child(String name, String ssn, int childNo){
        super(name, ssn);
        this.ChildNo = childNo;
    }

    /*
    Child(){
        System.out.println("Child Class Constructor...");
    }
     */
}
