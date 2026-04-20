package module02_Extending_Thread_Class;

public class MyThread extends Thread{

    public void run(){
      for(int i=0;i<10;i++){
          System.out.println("child thread");
      }
    }
}
