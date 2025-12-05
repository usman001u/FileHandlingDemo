package Threads;

class Race1 {
    int value=0;
    synchronized public void increment(){
        value++;
    }
    synchronized public void decrement(){
        value--;
    }
    synchronized public void showvalue(){
        System.out.println("value="+value);
    }
}

public class SynchronisedMethods {
    public static void main(String[] args) {
        System.out.println("Main Starts...");
        Race1 r1 = new Race1(); //IN THIS SYN METHODS FIRST WE HAVE TO CREATE AN OBJ
        r1.showvalue();
        Runnable task1 =() ->{
            System.out.println("task1 Started" );
            r1.increment();
            r1.showvalue();
            r1.decrement();
            r1.showvalue();
            System.out.println("task1 Finished" );
        };
        Runnable task2 =() ->{
            System.out.println("task2 Started" );
            r1.increment();
            r1.showvalue();
            r1.decrement();
            r1.showvalue();
            System.out.println("task2 Finished" );
        };
        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);
        thread1.start();
        thread2.start();
        System.out.println("Main Ends...");

    }
}
