public class marks{
    public static <T,U>void display(T name,U marks){
        System.out.println("student name:"+name);
         System.out.println("student marks:"+marks);
    }
    public static void main(String[]args){
        display("raja",100);
        display("ravi",100);
        display("ragu",99);
    }
}
