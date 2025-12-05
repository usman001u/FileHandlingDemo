package Threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadExecutor {
    public static void main(String[] args) {
        System.out.println("Main Starts...");
        ExecutorService ES1 = Executors.newSingleThreadExecutor();//
        Runnable Task1 =() ->{
            System.out.println("Task1 Starts...");
            for(int i=1;i<=10;i++){
                System.out.println("Running Task1: ");
            }
            System.out.println("Task1 Ends...");
        };
       // ExecutorService ES1 = Executors.newSingleThreadExecutor();
        ES1.submit(Task1);
        ES1.shutdown();

        System.out.println("Main Ends...");
    }
}
