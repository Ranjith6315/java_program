class animal {
    void sound(){
        System.out.println("Animal is sound");
    }
    
}
class dog extends animal{
    @Override
    void sound(){
        System.out.println("dog is sound");
    }
}
class cat extends animal{
    @Override
    void sound(){
        System.out.println("cat is sound");
    }
}
public class inheritance{
    public static void main(String[]args){
        animal r=new animal();
        dog s=new dog();
        cat d= new cat();
        r.sound();
        s.sound();
        d.sound();
    }
}
    

