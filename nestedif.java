import java.util.Scanner;
public class nestedif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks:");
        int marks = sc.nextInt();
        if (marks >= 35) {
            System.out.println("pass");
            if(marks>=75){
                System.out.println("Distinction");
            }
            else{
                System.out.println("not Distinction");
            }
        } else {
            System.out.println("fail");
        }
        sc.close();
    }
}
