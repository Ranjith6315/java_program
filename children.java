 class parent {
    void display(){
        System.out.println("parent class method");
    }

}
class child extends parent{

    void display(){
        System.out.println("child class method");
    }
    void show (){
        display();
        super.display();
    }

}
public class  children{
    public static void main(String[]args){
        child c=new child();
        c.show();
    }
}