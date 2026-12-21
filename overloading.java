public class overloading {
     String name;
     int age;
     String department;
    overloading(){
        name="unknown";
        age=0;
        department ="not entered";
    }
     overloading(String n){
        name=n;
        age=15;
        department ="cs";
    }
     overloading(String n, int a){
        name=n;
        age=a;
        department ="AI&DS";
    }
    overloading(String n,int a,String i){
        name=n;
        age=a;
        department =i;
    }
 
    void display(){
        System.out.println("Student name:"+name);
        System.out.println("Student age:"+age);
        System.out.println("Student department:"+department);

    }

    
public static void main(String[]args){
    overloading s1= new overloading();
    overloading s2= new overloading("ABC");
    overloading s3= new overloading("XYZ",26);
    overloading s4= new overloading("DEC",26,"ECE");

    s1.display();
    s2.display();
    s3.display();
    s4.display();
}
}
