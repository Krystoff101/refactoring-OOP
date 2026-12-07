package lessons;

public class RaceRunnable implements Runnable{
    private String  racerName;

   public RaceRunnable(String racerName){
        this.racerName = racerName;

    }
    @Override
    public void run() {
            int position = 0;

            while(position<100){
                int move = (int)(Math.random()* 10) + 1;
                position += move;
                System.out.println(racerName + " ->" + position);
                try{
                    Thread.sleep(300);
                }catch(InterruptedException e){
                    e.printStackTrace();
                }

             }
        System.out.println(racerName + " Wins!");


    }
}
