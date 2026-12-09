import java.util.Scanner;
public class largest {
    public static void main (String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter a number1:");
        int number1 = sc.nextInt();
        System.out.println("enter a number2:");
        int number2=sc.nextInt();
        if(number1>number2){
            System.out.println("largest number");

        }
        sc.close();

    }
    
}
