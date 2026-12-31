import java.util.function.BiFunction;
public class multiply {
    public static void main(String[]args){
        BiFunction<Integer,Integer,Integer>multi=(a,b)->a*b;
        int result =multi.apply(10,5);
        System.out.println("multiply:"+result);
    }
    
}
