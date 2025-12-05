package Threads;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPool2 {
    public static void main(String[] args) {
        System.out.println("Main Starts...");
        int cores = Runtime.getRuntime().availableProcessors(); //IMPORTANT 1
        System.out.println("Cores: " + cores);
        ScheduledExecutorService ES1 = Executors.newScheduledThreadPool(cores); //2
        Runnable task1 = () ->{
            System.out.println("Running task1");
        };
         ES1.scheduleAtFixedRate(task1,0,5, TimeUnit.SECONDS); //3
         ES1.scheduleWithFixedDelay(task1,0,5, TimeUnit.SECONDS);
            //    ES1.shutdown();
        System.out.println("Main Ends...");
    }
}
