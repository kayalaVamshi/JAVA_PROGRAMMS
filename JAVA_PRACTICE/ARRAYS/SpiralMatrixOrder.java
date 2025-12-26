package ARRAYS;
import java.util.*;
public class SpiralMatrixOrder {

    public static void PrintSpiralOrder(int arr[][],int n,int m){

        int rowStart=0,rowEnd=n-1,colStart=0,colEnd=m-1;
              while(rowStart<=rowEnd && colStart<=colEnd){
        for(int i=colStart;i<=colEnd;i++){
            System.out.print(arr[rowStart][i]+" ");

        }
        rowStart++;
        for(int i=rowStart;i<=rowEnd;i++){

            System.out.print(arr[i][colEnd]+" ");
        }
        colEnd--;
        for(int i=colEnd;i>=colStart;i--)
        {
            System.out.print(arr[rowEnd][i]+" ");
        }
        rowEnd--;
        for(int i=rowEnd;i>=rowStart;i--){
            System.out.print(arr[i][colStart]+" ");
        }
        colStart++;

    }

    }
    public static void main(String args[]){
        Scanner scn=new Scanner(System.in);
        System.out.println("enter number of rows in matrix : ");
        int n=scn.nextInt();
        System.out.println("enter number of coloumnsin matrix :");
        int m=scn.nextInt();
        System.out.println("enter array elements :: ");
        int [][] arr=new int [n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=scn.nextInt();
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    
    PrintSpiralOrder(arr,n,m);

    }
}
