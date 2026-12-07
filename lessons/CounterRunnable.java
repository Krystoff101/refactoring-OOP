package lessons;

public class CounterRunnable implements Runnable{

    @Override
    public void run(){

        for(int i = 1; i <= 5; i++){
            System.out.println(Thread.currentThread().getName() + ": " + i);
            try{
                Thread.sleep(500);
            }catch (InterruptedException e){
                e.printStackTrace();
            }

        }



    }
}
