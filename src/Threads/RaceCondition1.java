package Threads;

class Counter{
    private int value=0;
    synchronized public void increment(){
        value++;
    }
    synchronized public void decrement(){
        value--;
    }
    synchronized public void ShowValue() {
        System.out.println(value);
    }
}

public class RaceCondition1 {
    public static void main(String[] args) {
        System.out.println("Main Starts...");
        Counter counter = new Counter();
        counter.ShowValue();
        Runnable r1 = () ->{
            System.out.println("Thread-1 Starts...");
            counter.increment();
            counter.ShowValue();
            System.out.println("Thread-1 Ends...");
        };
        Runnable r2 = () ->{
            System.out.println("Thread-2 Starts...");
            counter.decrement();
            counter.ShowValue();
            System.out.println("Thread-2 Ends...");
        };
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
        System.out.println("Main Ends...");
    }
}
