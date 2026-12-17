public class passbyvalue {
    static void change(int x){
        x= 100;
        System.out.println("Inside method :"+x);

    }
    public static void main (String []args){
        int a =30;
        System.out.println("Before method:"+a);
        change(a);
        System.out.println("after method:"+a);
    }
    
}
