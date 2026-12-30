import java.util.*;
public class order {
    public static void main(String []args){
        ArrayList<Integer>marks=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a marks:");
        for(int i=0;i<5;i++){
            marks.add(sc.nextInt());
        }
        Collections.sort(marks);
        System.out.println("Ascending order");
        System.out.println(marks);
        Collections.sort(marks,Collections.reverseOrder());
        System.out.println("Descending order");
        System.out.println(marks);
        sc.close();
    }
    
}
