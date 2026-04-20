package module_01_Interview_Questions;

public class OrderedThread {
    public static void main(String[] args) {

    //t1.join() make the main thread wait until t1 completes
        // approach is helpful when task need to be completed sequencially
        //

        Thread t1 = new Thread(()-> System.out.println("Thread t1 is running"));
        Thread t2 = new Thread(()-> System.out.println("Thread t2 is running"));
        Thread t3 = new Thread(()-> System.out.println("Thread t2 is running"));

        try {
            t1.start();
            t1.join();

            t2.start();
            t2.join();

            t3.start();
            t3.join();
        }



        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
