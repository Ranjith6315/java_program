import java.util.Scanner;
public class citizenship {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age:");
        int age =sc.nextInt();
        if (age>=18){
            System.out.println("your are eligible");
            if (age>=28){
                System.out.println("you are indian citizen");
            }
            else{
                System.out.println("you are not indian citizen");
            }
        }
        else{
            System.out.println("you are not eligible");
        }
        sc.close();
        }
    
}
