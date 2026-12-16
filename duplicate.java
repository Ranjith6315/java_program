import java.util.Scanner;
public class duplicate {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enetr row:");
        int row =sc.nextInt();
        int[]arr=new int[row];
        System.out.println("Enetr array element:");
        for(int i =0;i<row;i++){
            arr[i]=sc.nextInt();
        }
        for (int i =0;i<arr.length;i++){
            for(int j =i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    System.out.println("duplicate element:"+ arr[i]);
                }
            }
        }
        sc.close();
    }
    
}
