package Threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPool {
    public static void main(String[] args) {
        System.out.println("Main Starts...");
        ExecutorService ES = Executors.newCachedThreadPool();//

        Runnable Task1= () ->{
          for(int i=1;i<=5;i++){
              System.out.println("Task1 Running...");
          }
        };

        //for(int i=1;i<=5;i++){
        //ExecutorService ES = Executors.newCachedThreadPool();
            ES.submit(Task1);
            //ES.shutdown();
        //}
        ES.shutdown();

        System.out.println("Main Ends...");
    }
}
