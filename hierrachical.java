class animal {
    void eat(){
        System.out.println("Animal ");
    }
    
}
class dog extends animal{
    void bark(){
        System.out.println("dog is barking");
    }
}
class cat extends animal{
    void meow(){
        System.out.println("cat is meow");
    }
}
public class hierrachical{
    public static void main(String[]args){
        dog s=new dog();
        cat d= new cat();
        s.eat();
        s.bark();
        d.eat();
        d.meow();
    }
}
    

