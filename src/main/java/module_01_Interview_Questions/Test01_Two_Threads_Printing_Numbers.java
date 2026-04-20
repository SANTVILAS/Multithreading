package module_01_Interview_Questions;

public class Test01_Two_Threads_Printing_Numbers {

    public static void main(String[] args) {

        Thread evenThread = new Thread(()->{
           for(int i=0;i<20;i=i+2){

               System.out.println("Even Thread"+i);

               try {
                   Thread.sleep(1000);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
           }

        });


        Thread oddThread = new Thread(()->{
           for(int i=1;i<20;i=i+2){
               System.out.println("odd Number"+i);
           }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        oddThread.start();
        evenThread.start();

    }
}
