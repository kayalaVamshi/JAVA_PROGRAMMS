package FUNCTIONS;
import java.util.*;
public class ReturnArray {
    public static int[] fun(int arr[]){
        return arr;

    }
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter array size : ");
        int n= scn.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scn.nextInt();
        }
        int temp[]=fun(arr);
        for(int i=0;i<temp.length;i++){
            System.out.println(temp[i]);
        }

    }
    
}
