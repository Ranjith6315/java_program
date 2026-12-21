public class thisfunction {
    String name ="ABC";
    void display(){
        System.out.println(name);
    }
    void show(thisfunction s){
        s.display();
    }
    void calldisplay(){
        show(this);
    }
    public static void main(String[]args){
        thisfunction s1 = new thisfunction();
        s1.calldisplay();
    }
    
}
