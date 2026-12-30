import java.util.*;
class Employee implements Comparable<Employee>{
    int id;
    String name;
    int marks;
    Employee(int id,String name,int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    public int compareTo(Employee s){
        return this.marks-s.marks;
    }
}
public class employe {
    public static void main(String[]args){
        ArrayList<Employee>employee=new ArrayList<>();
        Scanner sc =new Scanner(System.in);
        for(int i =0;i<3;i++){
            System.out.println("enter a id:");
            System.out.println("enter a name:");
            System.out.println("enter a marks:");
            employee.add(new Employee(sc.nextInt(),sc.next(),sc.nextInt()));
        }
        Collections.sort(employee);
        System.out.println("Students sorted by marks");
        for(Employee s:employee){
            System.out.println(s.id+" "+s.name+" "+s.marks);

        }
        sc.close();
    }
    
}
