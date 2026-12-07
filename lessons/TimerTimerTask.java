package lessons;

import java.util.Timer;
import java.util.TimerTask;

public class TimerTimerTask {
    public static void main(String[] args) {

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            int count = 3;
            @Override
            public void run() {
                System.out.println("Boss");
                count--;
                if(count < 0){
                    System.out.println("TASK COMPLETE");
                    timer.cancel();
                }

            }
        };
        timer.schedule(task,1000,1000);


    }
}
/*
Timer = Class that schedules tasks at specific times or periodically
Useful for: sending notification, scheduled updates, repetitive actions

TimerTask = Represents the task that will be executed by the Timer
You will extend the TimerTask class to define your task
Create a subclass of TimerTask and @Override run()
 */