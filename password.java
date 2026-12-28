import java.util.Scanner;
public class password {   
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a password:");
        String b =sc.nextLine();
        if (b.length()<8){
            throw new IllegalArgumentException("password must contains atleast 8 character");
        }
        else{
            System.out.println("password is accepted");
        }
        sc.close();
    }
    
    
}

