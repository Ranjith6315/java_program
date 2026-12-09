import java.util.Scanner;
public class threenumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number1:");
        int number1 = sc.nextInt();
        System.out.println("enter a number2:");
        int number2 = sc.nextInt();
        System.out.println("enter a number3:");
        int number3 = sc.nextInt();
        if(number1>number2){
            System.out.println("largest number is :"+number1);
            if (number3>number1){
                System.out.println("largest number is:"+number3);
            }
        }
        else{
            System.out.println("largest number is"+number2);
        }
        sc.close();
    }
    
}
