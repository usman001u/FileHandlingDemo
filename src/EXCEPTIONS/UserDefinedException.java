package EXCEPTIONS;

public class UserDefinedException extends Exception {
    public UserDefinedException(String message) {
        super(message);
    }

    public static void vote(int age) throws UserDefinedException {
       // try {
            if (age < 18) {
                throw new UserDefinedException("You are too young");
            }
            else{
        //catch(Exception e) {
            System.out.println("You are eligible to vote");
        }
    }


    public static void main(String[] args) throws UserDefinedException {
        UserDefinedException ue = new UserDefinedException("UserDefinedException");
        try {
            vote(110);
        }
        catch(UserDefinedException e) {
            System.out.println(e);
        }


    }
}
