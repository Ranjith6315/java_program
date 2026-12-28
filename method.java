import java.util.Scanner;
public class method {
    static void divide(int a,int b) throws Exception {
        if (b==0){
            throw new ArithmeticException("it is not divide by zero");
        }
        int result=a/b;
        System.out.println("divide number is:"+result);
    }
    
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number1:");
        int a=sc.nextInt();
        System.out.println("enter a number2:");
        int b=sc.nextInt();
        try{
            divide(a,b);

        }
        catch(Exception e){
             System.out.println("Error: "+ e.getMessage());

        }
        sc.close();


    }
}
