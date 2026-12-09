package chap3.p54;

public class RemoteControlExample {
    public static void main(String[] args){
        RemoteControl rc;
        rc = new Television();
        rc.turnOn();
        rc.setVolume(20);
        rc.turnOff();

        rc = new Audio();
        rc.turnOn();
        rc.setVolume(5);
        rc.turnOff();
//        System.out.println(rc);

        RemoteControl rc1 = new RemoteControl() {
            @Override
            public void turnOn() {
                System.out.println("RemoteControl - turnOn()");
            }

            @Override
            public void turnOff() {
                System.out.println("RemoteControl - turnOff()");
            }

            @Override
            public void setVolume(int volume) {

            }
        };

        rc1.turnOn();
        rc1.turnOff();
    }
}
