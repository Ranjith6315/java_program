import java.util.function.Consumer;
public class lamada {
    public static void main(String[]args){
        Consumer <String>display=name->{
            System.out.println("student name:"+name);
        };
        display.accept("ABC");
    }
    
}
