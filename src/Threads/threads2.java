package Threads;

public class threads2 {

        public static void main(String[] args) {
            System.out.println("MAIN starts...");

            Runnable r1 =  () ->{
                System.out.println("Task-1 starts..");
                for(int j=1;j<=5;j++)
                {
                    System.out.print(j+" ");
                }
                System.out.println("Task-1 ends..");
            };

            Runnable r2 =  ()->{
                System.out.println("Task-2 starts..");
                for(int j=6;j<=10;j++)
                {
                    System.out.print(j+" ");
                }
                System.out.println("Task-2 ends..");
            };

            Thread t1 = new Thread(r1);
            t1.start();

            try{
                System.out.println("thread-1 is going to sleep");
                t1.sleep(5000);
                System.out.println("thread-2 came back from sleep");
            }catch(InterruptedException e){
                System.out.println("Main thread interrupted");
            }

            Thread t2 = new Thread(r2);
            t2.start();

            System.out.println("MAIN ends...");
        }
    }
