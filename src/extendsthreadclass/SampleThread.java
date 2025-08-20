package extendsthreadclass;

public class SampleThread extends Thread{

   public SampleThread(){
       start(); // it will start the thread
   }

    @Override
    public void run() { // it will start running the thread
       try {
           System.out.println("Part1 - printing numbers in ascending order 1-10");
           for (int i = 1; i <= 10; i++) {
               System.out.println("i value is : " + i);
               Thread.sleep(1); // this thread will go for sleep for 1ms=0.001s
           }
       } catch (Exception e){
           System.out.println("Exception occurred : "+e.getMessage());
       }
    }
}
