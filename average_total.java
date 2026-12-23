class calculate{
    int c;
    int d;
    void mark(int a,int b){
        c=a+b;
        d=c/2;
        System.out.println("Total: "+ c +" Average: "+d);

    }
    void mark(int a,int b,int c){
        c=a+b+c;
        d=c/2;
        System.out.println("Total: "+ c +" Average: "+d);

    }
    void mark(int a,int b,int c,int d){
        c=a+b+c+d;
        d=c/2;
        System.out.println("Total: "+ c +" Average: "+d);

    }
}
public class average_total {
    public static void main(String[] args) {
        calculate a = new  calculate();
        System.out.println("Student1..");
        a.mark(45, 56);
        System.out.println("Student2..");
        a.mark(34, 90, 45);
        System.out.println("Student3..");
        a.mark(34, 45, 67, 90);
    }
}