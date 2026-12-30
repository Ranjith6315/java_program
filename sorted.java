import java.util.*;
class Student implements Comparable<Student>{
    int id;
    String name;
    int marks;
    Student(int id,String name,int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    public int compareTo(Student s){
        return this.marks-s.marks;
    }
}
public class sorted {
    public static void main(String[]args){
        ArrayList<Student>students=new ArrayList<>();
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a id:");
        System.out.println("enter a name:");
        System.out.println("enter a marks:");
        for(int i =0;i<3;i++){
            students.add(new Student(sc.nextInt(),sc.next(),sc.nextInt()));
        }
        Collections.sort(students);
        System.out.println("Students sorted by marks");
        for(Student s:students){
            System.out.println(s.id+" "+s.name+" "+s.marks);

        }
        sc.close();
    }
    
}
