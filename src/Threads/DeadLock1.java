package Threads;

public class DeadLock1 {
    public static void main(String[] args) {
        String s1 = new String("Hello");
        String s2 = new String("Mohammed Usman Shaikh");

        Runnable t1 = () -> {
            System.out.println("Thread-1 Started the Execution");
            System.out.println("Thread-1 waiting to lock s1 ");
            synchronized (s1) {
                System.out.println("Thread-1 Locked s1");
                System.out.println("Thread-1 -> s1 : "+s1);
             //   System.out.println("Thread-1 paused the execution");
                try {
                    System.out.println("Thread-1 paused the execution");
                   // s1.wait(2000);
                    s1.wait();
                    System.out.println("Thread-1 resumes s1");
                }
                catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
               // System.out.println("Thread-1 resumes s1");
                System.out.println("Thread-1 COMPLETED s1");
                System.out.println("Thread-1 UNLOCKS s1");

                synchronized (s2) {
                    System.out.println("Thread-1 Locked s2");
                    System.out.println("Thread-1 -> s2 : "+s2);
                    System.out.println("Thread-1 UNLOCKS s2");
                    System.out.println("Thread-1 UNLOCKED s1");
                    System.out.println("Thread-1 Ends The Execution");
                }

            }
        };
        Runnable t2 = () -> {
            synchronized (s2) {
                System.out.println("Thread-2 Started the Execution");
                System.out.println("Thread-2 waiting to lock s2 ");
                System.out.println("Thread-2 Locked s2");
                System.out.println("Thread-2 -> s2 : "+s2);
                System.out.println("Thread-2 Waiting to lock s1");
            }
            synchronized (s1) {
                System.out.println("Thread-2 Locked s1");
                System.out.println("Thread-2 -> s1 : "+s1);
               s1.notify();
                System.out.println("Thread-2 COMPLETED s1");
                System.out.println("Thread-2 COMPLETED s2");
                System.out.println("Thread-2 UNLOCKS s1");
                System.out.println("Thread-2 UNLOCKS s2");
                System.out.println("Thread-2 Ends The Execution");

            }
        };
        Thread thread1 = new Thread(t1);
        Thread thread2 = new Thread(t2);
        thread1.start();
        thread2.start();
    }
}
