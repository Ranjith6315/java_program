import java.util.Scanner;
public class employee {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        try{
            System.out.println(" process is started");
        try{
             System.out.println("Enter a salary:");
            double s=sc.nextDouble();
            System.out.println("Enter a bonus:");
            double b =sc.nextDouble();
            double result =s+b;
            System.out.println("the final salary amount :"+result);

        }
        catch(Exception e){
            System.out.println("Error:invalid input integer ");
        }
        System.out.println("employee details checked");
        int [] employee ={101,102,103};
        System.out.println("employee:"+employee[5]);
    }
    catch(Exception e){
        System.out.println("error:unable to process the employee");
    }
    System.out.println("application is completed");
    
     sc.close();
    }
    
}
