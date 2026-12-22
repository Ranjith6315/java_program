 class school {

    void display(){

    System.out.println("welcome school");
    }
}
class  teacher extends school{
    void display1(){
        System.out.println("welcome student");
    }

}
class student extends teacher{
    void display2(){
        System.out.println("welcome teacher");
    }

}
public class multilevel{
    public static void main(String[]args){
        student d = new student();
        d.display();
        d.display1();
        d.display2();
    }

}
