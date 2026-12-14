package chap4.p13;

public class Member implements Cloneable{
    public String id;
    public String name;
    public String password;
    public int age;
    public boolean adult;
    int[] arr;

    public Member(String id, String name, String password, int age, boolean adult, int arr[]){
        this.id = id;
        this.name = name;
        this.password = password;
        this.age = age;
        this.adult = adult;
        this.arr = arr;
    }

    public Member getMember(){
        Member cloned = null;

        try{
            cloned = (Member) clone();
        } catch(CloneNotSupportedException e){
        }
        return cloned;
    }

}
