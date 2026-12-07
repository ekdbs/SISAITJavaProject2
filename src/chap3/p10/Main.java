package chap3.p10;

public class Main {
    static void main() {
        Child c = new Child("홍길동", "123456-1234567", 1);

        System.out.println("name : " + c.name);
        System.out.println("ssn : " + c.ssn);
        System.out.println("childNo : " + c.ChildNo);
    }
}
