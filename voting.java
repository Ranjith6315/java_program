import java.util.Scanner;
public class voting{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age=sc.nextInt();
        if (age>=18){
            System.out.println("you are eligible for vote");
        }
        else{
            System.out.println("You are not eligible for vote15");
        }
        sc.close();
    }

    
}
