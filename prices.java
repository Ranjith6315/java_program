import java.util.*;
public class prices {
    public static void main(String[]args){
    TreeSet<Integer>cost= new TreeSet<>();
    Scanner sc =new Scanner (System.in);
    System.out.println("enter a product prices:");
    for(int i=0;i<5;i++){
        cost.add(sc.nextInt());

    }
     System.out.println("Ascending order:"+cost);
     System.out.println("Descending order:"+cost.descendingSet());
     System.out.println("largest price:"+cost.higher(10000));
     System.out.println("smallest price:"+cost.lower(5000));
     sc.close();
}
}
