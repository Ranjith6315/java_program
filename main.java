 import java.util.Scanner;
 class series {
    static int fibonacci(int n){
        if(n<=1){
            return n;
        }
        else{
            return fibonacci(n-1)+fibonacci(n-2);
        }
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number:");
        int n=sc.nextInt();
        for(int i =0;i<n;i++){
        System.out.print("fibonacci series:"+ fibonacci(i));
        }
        sc.close();

    }

    
}
