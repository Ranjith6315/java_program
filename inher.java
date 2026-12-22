 class animal {
    void eat(){
        System.out.println("Animal is eating");
    }
    
}
class dog extends animal{
    void bark(){
        System.out.println("dog is barking");
    }
}
public class inher{
    public static void main(String[]args){
        dog s=new dog();
        s.eat();
        s.bark();
    }
}