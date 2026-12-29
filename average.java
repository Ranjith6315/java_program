import java.util.*;
public class average {
    public static void main(String[]args){
        ArrayList<Integer> average =new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a input:");
        String input =sc.nextLine();
        String []numbers=input.split(" ");
        List<Integer>validNumbers=new ArrayList<>();
        boolean hasInvalidInputs=false;
        for (String num:numbers){
            try{
                validNumbers.add(Integer.parseInt(num));
            }
            catch(NumberFormatException e){
                hasInvalidInputs=true;
            }
        }
        if(validNumbers.isEmpty()){
            System.out.println("No valid integer to calculate average");
        }
        else{
            double sum =0;
            for(int number:validNumbers){
                sum+=number;
            }
            double av=sum/validNumbers.size();
            System.out.println("Average:"+av);
        }
        sc.close();

    }
    
}
