import java.util.*;
public class employee {
    public static void main(String[]args){
        ArrayList<Integer>salary=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a salary:");
        for(int i=0;i<5;i++){
            int s =sc.nextInt();
            salary.add(s);
        }
        System.out.println("employee salary are:"+salary);
        System.out.println("employee salary count:"+salary.size());
        System.out.println("employee salary:"+salary.contains(25000));
        System.out.println("employee update salary:"+salary.set(1,100000));
        System.out.println("employee salary are:"+salary);
        sc.close();
    }
    
}
