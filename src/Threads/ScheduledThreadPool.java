package Threads;

import java.util.concurrent.ScheduledThreadPoolExecutor;

public class ScheduledThreadPool {
    public static void main(String[] args) {
        System.out.println("Main Starts...");
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Cores: " + cores);
        ScheduledThreadPoolExecutor ex1 = new ScheduledThreadPoolExecutor(cores);//
        Runnable Task2= ()->{
            System.out.println("Task2 Running..."); //THAT SHOULD EXECUTE THE TASK SUBMITTED IN THE QUEUE
        };
        for(int i=1;i<=7;i++){ //We can decide HOW many no's of thread can be created in thread pool,
            ex1.submit(Task2);//THAT SHOULD EXECUTE THE TASK
        }
        ex1.shutdown();
        System.out.println("Main Ends...");
    }
}
