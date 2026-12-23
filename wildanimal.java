abstract class Animal{
    abstract void sound();
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("dog is braks");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat is meow");
    }
}
public class wildanimal {
    public static void main(String[]args){
        Dog d=new Dog();
        Cat c=new Cat();
        d.sound();
        c.sound();
    }
    
}
