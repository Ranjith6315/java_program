import java.util.Scanner;
public class largest {
    public static void main (String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter rows:");
        int rows=sc.nextInt();
        System.out.println("Enter column:");
        int column=sc.nextInt();
        int[][] arr = new int[rows][column];
        System.out.println("Enter arrays element:");
        for (int i=0;i<rows;i++){
            for (int j=0;j<column;j++){
                arr[i][j]=sc.nextInt();

            }
        }
        int max =arr[0][0];
        for(int i =0;i<rows;i++){
            for(int j=0;j<column;j++){
                if(arr[i][j]>max){
                    max=arr[i][j];
                }
            
            }
        }
        System.out.println("First largest:"+max);
        sc.close();
    }
}    