import java.util.Scanner;
public class transpose {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter row:");
        int row=sc.nextInt();
        System.out.println("Enter column:");
        int column=sc.nextInt();
        int [][]transpose = new int[row][column];
        System.out.println("Enter  matrix:");
        for (int i = 0;i<row;i++){
            for (int j =0;j<column;j++){
                transpose[i][j]=sc.nextInt();
            }
        }
        System.out.println("Transpose matrix:");
        for (int i=0;i<column;i++){
            for (int j= 0;j<row;j++){
                System.out.print(transpose[j][i]+" ");
            }
            System.out.println();
        }
        sc.close();

    }
    
}
