package chap4;

public class SystemEnvExample {
    static void main() {
        String javaHome = System.getenv("path");
        System.out.println("Path : " + javaHome);
    }
}
