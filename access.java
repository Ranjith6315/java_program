public class access {
     public static void main(String []args){
        int[] numbers={10,20,30};
        try{
            int result =10/2;
            System.out.println(numbers[5]);

        }
        catch(ArithmeticException e){
            System.out.println("cannot divide by zero ");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("invalid array index");
        }
          System.out.println("program completed ");
    }
    
}
