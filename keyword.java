public class keyword {
    String name;
    int age;
    keyword(String name,int age){
        this.name=name;
        this .age=age;
    }
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);

    }

    
public static void main(String[]args){
    keyword  s1= new keyword("abc",25);
    s1.display();
}
}
    
