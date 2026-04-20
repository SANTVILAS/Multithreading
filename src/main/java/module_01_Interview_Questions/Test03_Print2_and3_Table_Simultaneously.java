package module_01_Interview_Questions;

public class Test03_Print2_and3_Table_Simultaneously {


    public static void printTable(int n){

        for(int i=1;i<10;i++){

            System.out.println(n * i);
        }

    }


    public static void main(String[] args) {

//        printTable(3);
//
//        System.out.println(Thread.currentThread().getName());

        Runnable evenThread = ()->{
             printTable(2);
        };

        Runnable oddThread = ()->{
            printTable(3);
        };


        new Thread(evenThread).start();
        new Thread(oddThread).start();

    }
}
