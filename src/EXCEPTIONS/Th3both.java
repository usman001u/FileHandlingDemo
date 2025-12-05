package EXCEPTIONS;
class maincalls{
    public static void test(int num1,int num2) throws IllegalArgumentException
    {
        if(num2==0){
            IllegalArgumentException i1=new IllegalArgumentException("Not Allowed Buddy");
            throw i1;
        }
        int res=num1/num2;
        System.out.println("result="+res);
    }
}
public class Th3both {
    public static void main(String[] args) {
        maincalls a = new maincalls();
        try {
            a.test(10, 0);
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }
}
