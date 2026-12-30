import java.util.*;
public class iterator {
    public static void main(String []args){
        ArrayList<String>students =new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++){
            students.add(sc.nextLine());
        }
        Iterator<String >itr=students.iterator();
        while(itr.hasNext()){
            String name=itr.next();
            if(name.equals(" akil")){
                itr.remove();
            }

        }
        System.out.println("updated students list");
        System.out.println(students);
        sc.close();
    }
    
}
