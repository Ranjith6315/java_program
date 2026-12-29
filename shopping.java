import java.util.*;
public class shopping {
    public static void main(String[]args){
        List<String>shop=new ArrayList<>();
        shop.add("milk");
        shop.add("egg");
        shop.add("sugar");
        shop.add("salt");
        shop.add("breads");
         shop.add("fruit");
         System.out.println("product list:"+shop);
         System.out.println("product list:"+shop.set(1,"ghee"));
         System.out.println("product list:"+shop.contains("breads"));
         System.out.println("product list:"+shop.remove(3));
         System.out.println("final product list:"+shop);

    }

}
    

