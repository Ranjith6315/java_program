import java.util.Scanner;
public class elements {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a block :");
        int block=sc.nextInt();
        System.out.println("Enter row:");
        int row = sc.nextInt();
        System.out.println("Enter column:");
        int column = sc.nextInt();
        int[][][] arr=new int[block][row][column];
        System.out.println("Enter array element:");
        for(int i=0;i<block;i++){
            for(int j=0;j<row;j++){
                for(int k=0;k<column;k++){
                    arr[i][j][k]=sc.nextInt();
                }
            }
        }
        for(int i=0;i<block;i++){
            for(int j=0;j<row;j++){
                for(int k=0;k<column;k++){
                    System.out.print(arr[i][j][k] + " ");
                }
            }
            System.out.println();
        }
        sc.close();

    }
    
}
