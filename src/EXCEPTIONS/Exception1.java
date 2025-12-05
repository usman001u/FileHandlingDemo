package EXCEPTIONS;

public class Exception1 {
    public static void main(String[] args) {
        System.out.println("Program Started...");
           int a=10;
           int b=0;
           int c;

           if(b==0){
               System.out.println("file not found");
           }
           //try{
           else{
               c=a/b;
               System.out.println(c);
           }
        //}
        //catch(ArithmeticException e){ //Specific Exception
       // catch(Exception e){ //Generic Block Exception
           // System.out.println("Exception caught Cannot be divisible by zero");
      //  }
//        finally { //finally Block
//            System.out.println("Finally Ends...");
//        }
    System.out.println("Program Ends...");
    }
}
