import java.util.Scanner;
public class evenorodd {
    static void main (int a){
        if (a%2==0){
            System.out.println("even");
        }else{
            System.out.println("Odd");
        }
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number x:");
        int x=sc.nextInt();
        main(x);
        sc.close();
    }
    
}
