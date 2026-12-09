package chap3.p32;

public class HangukTire extends Tire{
    public HangukTire(String location, int maxRotation){
        super(location, maxRotation);
    }

    public boolean roll(){
        ++accumulatedRotation;
        if(accumulatedRotation<maxRotation){
            System.out.println(location + "HangukTire 수명 : " + (maxRotation - accumulatedRotation) + "회");
            return true;
        }else{
            System.out.println("*** " + location + " HangukTire 펑크 ***");
            return false;
        }


    }
}
