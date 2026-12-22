 class fruit {
    String name ="mango";

}
class juice extends fruit{
    String name = "apple juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }

}
public class detail{
    public static void main(String[]args){
        juice c=new juice();
        c.display();
    }
}