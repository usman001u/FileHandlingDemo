import java.util.PriorityQueue;

    public class priority1 {

        public static void main(String[] args) {
            System.out.println("Program starts...");

            PriorityQueue<Integer> pq1 = new PriorityQueue<Integer>();
            pq1.add(20);
            pq1.add(20);
            pq1.add(10);
            pq1.add(40);
            pq1.add(30);
            pq1.add(50);

//            while(pq1.isEmpty()==false){
//                System.out.println(pq1.poll());
//            }
            for(int i=0;i<pq1.size();i++){
                System.out.println(pq1.peek());
            }
            System.out.println("Program ends...");
        }
    }

