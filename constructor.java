 public class constructor {
    String name;
    int age;
 
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);

    }

    
public static void main(String[]args){
    constructor s1= new constructor();
    s1.display();
}
}