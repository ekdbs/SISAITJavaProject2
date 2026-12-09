package chap3.p14;

public class AirplaneExample {
    static void main() {
        SuperAirplane sa = new SuperAirplane();
        sa.takeOff();
        sa.fly();
        sa.flyMode = SuperAirplane.SUPER;
        sa.fly();
        sa.flyMode = SuperAirplane.NORMAL;
        sa.fly();
        sa.land();
    }
}
