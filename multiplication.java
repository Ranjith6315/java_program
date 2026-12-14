import java.util.Scanner;
public class multiplication{ 
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter row:");
        int row = sc.nextInt();
        System.out.println("Enter column:");
        int column=sc.nextInt();
        int[][] A = new int [row][column];
        int[][] B = new int [row][column];
        int[][] C = new int [row][column];
        System.out.println("Enter first matrix:");
        for(int i =0;i<row;i++){
            for(int j=0;j<column;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enetr second matrix:");
        for(int i =0;i<row;i++){
            for(int j=0;j<column;j++){
                B[i][j]=sc.nextInt();
            }
        }
        for(int i =0;i<row;i++){
            for(int j=0;j<column;j++){
                C[i][j]=A[i][j]*B[i][j];
            }
        }
        System.out.println("Addition Result:");
        for(int i =0;i<row;i++){
            for (int j =0;j<column;j++){
                System.out.print(C[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();

    }
    
}
