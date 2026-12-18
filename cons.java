 public class cons {
    String name;
    int age;
 
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);

    }

    
public static void main(String[]args){
    cons s1= new cons();
    s1.display();
}
}