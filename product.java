import java.util.Scanner;
public class product{   
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a quantity:");
        int b =sc.nextInt();
        if (b<=0){
            throw new IllegalArgumentException("quantity is greater than zero");
        }
        else{
           int total =100*b;
           System.out.println("total product cost is:"+total);
        }
        sc.close();
    }
    
    
}

