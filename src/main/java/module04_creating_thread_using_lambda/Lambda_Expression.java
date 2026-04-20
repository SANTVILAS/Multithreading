package module04_creating_thread_using_lambda;

//public class Lambda_Expression {
//    public static void main(String[] args) {
//         Runnable r = new Runnable() {
//             @Override
//             public void run() {
//                 System.out.println("Hello");
//             }
//         };
//
//         Thread t1 = new Thread();
//         t1.start();
//    }
//}

// this above whole thing can be converted into below code


public class Lambda_Expression {
    public static void main(String[] args) {
      //  Runnable r = () -> System.out.println("Hello");
        Runnable r = ()-> System.out.println("Hello");

        // Yahan functional interface k samne lamda expression likha hua hai
        // functional inteface can represent lamda expression
        //()-> System.out.println("Hello"); ==> ye run method ka implementation likha hua hai

        Thread t1 = new Thread(r);
        t1.start();
    }
}

// Thread t1 = new Thread(() -> System.out.println("Hello"));


