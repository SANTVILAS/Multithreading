package module03_Implementing_Runnable;

public class MyThread implements Runnable{

    @Override
    public void run() {
        for(int i=0;i<10;i++){
            System.out.println("This is child thread");
        }
    }
}
