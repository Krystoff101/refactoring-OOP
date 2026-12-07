package lessons;

public class CountdownThread implements Runnable {
    @Override
    public void run(){
            for(int i = 5; i >= 1; i--){
                System.out.println(i);
               try{
                   Thread.sleep(1000);
               }catch (InterruptedException e){
                   e.printStackTrace();
               }

            }
        System.out.println("Blast Off!");
    }
}
