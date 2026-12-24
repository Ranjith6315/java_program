abstract class vechilefuel{
    String brand;
    void start(){
        System.out.println("vechile started");
    }
    abstract void fuelType();
}
class CAR extends vechilefuel{
    void fuelType(){
        System.out.println("Disel");
    }
}
class BIKE extends vechilefuel{
    void fuelType(){
        System.out.println("petrol");
    }
}
public class fuel {
    public static void main(String []args){
        CAR c=new CAR();
        c.fuelType();
         BIKE b=new BIKE();
        b.fuelType();
    }
    
}
