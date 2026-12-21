public class calling {
    void add(){
        int a=10;
        int b=20;
        System.out.println(a+b);
    }
    void display(){
        System.out.println("calling method");
        this.add();
    }
    public static void main(String[]args){
        calling s1 =new calling();
        s1.display();
    }
    
}
