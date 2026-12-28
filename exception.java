public class exception {
    
     public static void main(String []args){
        int totalamount= 5000;
        int quantity=0;
        try{
            System.out.println("order process is started");
        try{
            int priceperitem=totalamount/quantity;
            System.out.println("price for item:"+priceperitem);

        }
        catch(ArithmeticException e){
            System.out.println("Error:cannot divide by zero ");
        }
        System.out.println("order details checked");
        int [] orderIds ={101,102,103};
        System.out.println("orderId:"+orderIds[5]);
    }
    catch(Exception e){
        System.out.println("error:unable to process the order");
    }
    System.out.println("application is completed");
    
}

    
}
