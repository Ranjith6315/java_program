import java.util.Scanner;
public class number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int number = sc.nextInt();
        if(number>=1){
            System.out.println("positive number");
        }
        else {
            System.out.println("negative number");
        }
        sc.close();

    }
    
}
