import java.util.Scanner;
public class element {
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
        for (int i=0;i<rows;i++){
            for(int j=0;j<column;j++){
                System.out.print(arr[i][j]+" ");

            }
             System.out.println();
        }
        sc.close();

    }
    
}
