package chap5;

public class ThreadTest01 {
    static void main() {
        for(int i = 0; i < 5; i++){
            System.out.println("thread");
            try{
                Thread.sleep(1000);
            }catch (Exception e){
            }
        }
    }
}
