import java.util.*;
public class course {
    public static void main(String[]args){
    HashSet<String>name= new HashSet<>();
    Scanner sc =new Scanner (System.in);
    System.out.println("enter a course name:");
    for(int i=0;i<5;i++){
        name.add(sc.next());

    }
     System.out.println(name);
    System.out.println("course is available:"+name.contains("html"));
    System.out.println(name.remove("java"));
    System.out.println(name);
     System.out.println("course size is:"+name.size());
     sc.close();

    }
    
}
