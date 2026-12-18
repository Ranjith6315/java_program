 public class cons {
    String name;
    int age;
    cons(String n,int a){
        name=n;
        age=a;
    }
 
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);

    }

    
public static void main(String[]args){
    cons s1= new cons( "ABC",21);
    cons s2= new cons( "XYZ",20);
    s1.display();
    s2.display();
}
}