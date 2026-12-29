import java.util.*;
public class movie {
    public static void main(String[]args){
        LinkedList<String> name=new LinkedList<>();
        Scanner sc =new Scanner (System.in);
        System.out.println("enter a movie name:");
        for(int i=0;i<5;i++){
            String n=sc.nextLine();
            name.add(n);
        }
        System.out.println("movie name:"+name);
        name.addFirst("nayagan");
        System.out.println("new movie:"+name);
         name.addLast("rayan");
        System.out.println("new movie:"+name);
        System.out.println(name.peek());
        System.out.println(name.poll());
        name.remove(3);
        System.out.println("movie is available:"+name.contains("jailer 2 "));
        System.out.println("number of movie:"+name.size());
        System.out.println("movie collection :"+name);



    }
    
}
