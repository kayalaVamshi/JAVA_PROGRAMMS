package ARRAYS;
import  java.util.*;

public class TransposeofMatrix {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter number of rows in matrix : ");
        int rows=scn.nextInt();
        System.out.println("enter number of coloumns in matrix  :");
        int cols=scn.nextInt();
        int arr[][]= new int[rows][cols];
        System.out.println("enter array elements :: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=scn.nextInt();
            }
        }
        System.out.println("The transpose of a matrix is ::");
        for(int i=0;i<cols;i++){
            for(int j=0;j<rows;j++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }

    }
}
