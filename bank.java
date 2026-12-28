import java.util.Scanner;
public class bank {   
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a balance:");
        int b =sc.nextInt();
        System.out.println("Enter a withdrawl:");
        double  w =sc.nextDouble();
        if (w>b||w<=0){
            throw new IllegalArgumentException("please check your balance");
        }
        else{
            double  f =b-w;
            System.out.println("remaining balance is:"+f);
        }
        sc.close();
    }
    
    
}

