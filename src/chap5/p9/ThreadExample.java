package chap5.p9;

public class ThreadExample {
    static void main() {
        Runnable beepTask = new BeepTask();
        Thread thread = new Thread(beepTask);
        thread.start();

        for(int i = 0; i < 5; i++){
            System.out.println("똥");
            try{
                Thread.sleep(500);
            }catch (Exception e){

            }
        }
    }
}
