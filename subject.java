import java.util.*;
public class subject {
    public static void main(String []args){
        ArrayList<String>subject=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a subject name:");
        for(int i=0;i<5;i++){
            subject.add(sc.nextLine());
        }
         ListIterator<String >itr=subject.listIterator();
          System.out.println("forward direction:");
          while(itr.hasNext()){
            String name=itr.next();
            System.out.println(name);
    }
     System.out.println("backward direction:");
        while(itr.hasPrevious()){
            String name=itr.previous();
            System.out.println(name);
    }
    System.out.println(subject);
    sc.close();
}
}