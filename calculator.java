import java.util.Scanner;
public class calculator {
    static int add( int a ,int b){
        return a+b;
    }
    static int sub( int a ,int b){
        return a-b;
    }
    static int mul( int a ,int b){
        return a*b;
    }
    static int div( int a ,int b){
        if(b==0){
            System.out.println("not divisible by 0");
        }
        return a/b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value a:");
        int a = sc.nextInt();
        System.out.println("enter vvalue b:");
        int b = sc.nextInt();
        System.out.print("enter a choice(add,sub,mul,div):");
        String choice = sc.next();
        if("add".equals(choice)){
            int c=add(a,b);
            System.out.println(c);
        }
        else if("sub".equals(choice)){
            int c=sub(a,b);
            System.out.println(c);
        }
        else if("mul".equals(choice)){
            int c=mul(a,b);
            System.out.println(c);
        }
        else if("div".equals(choice)){
            int c=div(a,b);
            System.out.println(c);
        }

        else{
            System.out.println("invalid choice");
        }
        sc.close();

    }
}