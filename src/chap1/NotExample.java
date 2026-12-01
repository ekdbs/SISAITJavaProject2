package chap1;

public class NotExample {
    public static void main(String[] args){
        boolean bPlay = true;
        System.out.println(bPlay); //t

        bPlay = !bPlay;
        System.out.println(bPlay); //f

        bPlay = !bPlay;
        System.out.println(bPlay); //t
    }
}
