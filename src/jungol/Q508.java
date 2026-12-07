package jungol;

public class Q508 {
    public static void main(String[] args){
        String[] arr = {"item", "count", "price", "pen", "20", "100", "note", "5", "95", "eraser", "110", "97"};

        for(int i = 0; i < arr.length; i++){
            if(i % 3 == 0 && i != 0 ){
                System.out.println();
            }
            System.out.printf("%10s", arr[i]);
        }
        System.out.println();
        System.out.println("-------------------------------------");
        System.out.printf("%10s%10s%10s\n", "item", "count", "price");
        System.out.printf("%10s%10d%10d\n", "pen", 20, 100);
        System.out.printf("%10s%10d%10d\n", "note", 5, 95);
        System.out.printf("%10s%10d%10d", "eraser", 110, 97);
    }
}
