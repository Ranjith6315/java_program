import java.util.*;
public class movies {
    public static void main(String[]args){
    LinkedHashSet<String>name= new LinkedHashSet<>();
    Scanner sc =new Scanner (System.in);
    System.out.println("enter a movie  name:");
    for(int i=0;i<5;i++){
        name.add(sc.next());

    }
     System.out.println(name);
    System.out.println("movie is available:"+name.contains("pattai"));
    System.out.println(name.remove("leo"));
    System.out.println(name);
     System.out.println("movie size is:"+name.size());
     sc.close();

    }
    
}
