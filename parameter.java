public class parameter {
     String name;
    int age;
    parameter(String n,int a){
        name=n;
        age=a;
    }
 
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);

    }

    
public static void main(String[]args){
    parameter s1= new parameter("ABC",30);
    s1.display();
}
    
}
