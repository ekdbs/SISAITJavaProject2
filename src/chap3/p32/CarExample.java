package chap3.p32;

public class CarExample {
    public static void main(String[] args){
        Car car = new Car();

        for(int i = 1; i <= 5; i++){
            int problemLocation = car.run();

            switch(problemLocation){
                case 1:
                    System.out.println("앞왼쪽 HangukTire로 교체");
                    car.tires[0] = new HangukTire("앞왼쪽", 15);
                    break;
                case 2:
                    System.out.println("앞오른쪽 HangukTire로 교체");
                    car.tires[1] = new HangukTire("앞오른쪽", 13);
                    break;
                case 3:
                    System.out.println("뒤왼쪽 HangukTire로 교체");
                    car.tires[2] = new HangukTire("뒤왼쪽", 14);
                    break;
                case 4:
                    System.out.println("뒤오른쪽 HangukTire로 교체");
                    car.tires[3] = new HangukTire("뒤오른쪽", 17);
                    break;
            }
            System.out.println("---------------------------------------");
        }
    }
}
