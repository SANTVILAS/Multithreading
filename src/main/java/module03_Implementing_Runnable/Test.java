package module03_Implementing_Runnable;


// here without creating implementation class , we have created object
public class Test {
    public static void main(String[] args) {
        Runnable r = new Runnable() {
            @Override
            public void run() {
                for(int i=0;i<10;i++){
                    System.out.println("child thread");
                }
            }
        };

        Thread t = new Thread(r);
        t.start();

        for(int i=0;i<10;i++){
            System.out.println("main thread");
        }
    }

}
