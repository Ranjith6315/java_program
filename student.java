import java.util.*;
class  InvalidMarksException extends Exception{
    InvalidMarksException(String mes){
        super(mes);
    }
}
public class student {
    static void checkmark(int marks) throws InvalidMarksException{

        if(marks>100 || marks<0){
            throw new InvalidMarksException("invalid marks");
        }
        if (marks>35){

            System.out.println("student pass : "+marks);
         if (marks>95){
            System.out.println("Student is the topper of class");
        }
    }
        else{
            System.out.println("student fail : "+marks);
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a marks:");
        int m = sc.nextInt();
        try{
           checkmark(m); 
        }
        catch(InvalidMarksException e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}

