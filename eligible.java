import java.util.Scanner;
public class eligible {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a age:");
        int age =sc.nextInt();
         if (age <18){
            throw new IllegalArgumentException("not eligible for vote");
          }
         else{
            System.out.println("eligible for vote");
         }
    sc.close();
    }
    
    
}
