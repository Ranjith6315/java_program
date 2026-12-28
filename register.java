import java.util.Scanner;
class InvalidAgeException extends Exception{
    InvalidAgeException(String message){
        super(message);
    }
}
public class register {
    static void checkage(int age)throws InvalidAgeException{
          if (age <18){
            throw new InvalidAgeException("not eligible for vote");
          }
         else{
            System.out.println("eligible for registration");
         }
    }
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a age:");
        int age =sc.nextInt();
        try{
            checkage(age);
        }
        catch(InvalidAgeException e){
            System.out.println("Error: "+ e.getMessage());
        }
  
    sc.close();
    }
    
    
}
