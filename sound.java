class vehicle{
    void start(){
        System.out.println("vehicles --car|bike|bus");
    }
}
class bus extends vehicle{
    @Override
    void start(){
        System.out.println("Bus is start");
    }
}
class car extends vehicle{
    @Override
    void start(){
        System.out.println("car is start");
    }
}
class bike extends vehicle{
    @Override
    void start(){
        System.out.println("Bike is start");
    }
}
public class sound {
    public static void main(String[] args) {
        vehicle v = new bike();
        v.start();
        vehicle b = new bus();
        b.start();
        vehicle c = new car();
        c.start();
        
    }
}