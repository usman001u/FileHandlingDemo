class Sample1 extends Object
    {
        int value=10;
        @Override
        protected void finalize()  {
            System.out.println("finalize() executed..");
        }
    }

    public class GarbageCollector {

        public static void main(String[] args) {
            System.out.println("Program Starts...");
            Sample1 s1 = new Sample1();
            System.out.println(s1.hashCode());
            System.out.println("s1:"+s1.value);
            s1 = null;
            System.gc();
            for (int i = 1; i <= 10; i++) {
                System.out.println(i);
            }
            System.out.println("Program Ends...");
        }
    }
