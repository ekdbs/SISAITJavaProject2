package baekjoon.cmd;
import java.util.*;

class CmdStack{
        private int[] ar = new int[0];
        private int index;

        public void push(int n){      //ok
            int[] temp = new int[ar.length + 1];

            for(int i = 0; i < ar.length; i++){
                temp[i] = ar[i];
                index = i;
            }

            temp[temp.length-1] = n;
            this.ar = temp;
        }

        public void size(){         //ok
            System.out.println(ar.length);
        }

        public void empty(){        //ok
            if(ar.length == 0){
                System.out.println(1);
            }else{
                System.out.println(0);
            }
        }

        public void top(){          //ok
            if(ar.length == 0){
                System.out.println(-1);
                return;
            }
            System.out.println(ar[ar.length-1]);
        }

        public void pop(){
            if(ar.length == 0){
                System.out.println(-1);
                return;
            }
            int[] temp = new int[ar.length-1];
            System.out.println(ar[ar.length-1]);
            for(int i = 0; i < ar.length-1; i++){
                temp[i] = ar[i];
            }
            ar = temp;
        }
    }
public class Q5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cmdNum = sc.nextInt();
        CmdStack cmdStk = new CmdStack();
        for(int i = 0; i < cmdNum; i++){
            String command = sc.next();

            switch(command){
                case "push" :
                    int n = sc.nextInt();
                    cmdStk.push(n);
                    break;
                case "pop":
                    cmdStk.pop();
                    break;
                case "size":
                    cmdStk.size();
                    break;
                case "empty":
//                    if(cmdStk.isEmpty()){
//                        System.out.println(1);
//                    }else{
//                        System.out.println(0);
//                    }
                    cmdStk.empty();
                    break;
                case "top":
//                    if(cmdStk.isEmpty()){
//                        System.out.println(-1);
//                    }
                    cmdStk.top();
                    break;
            }
        }
    }
}
