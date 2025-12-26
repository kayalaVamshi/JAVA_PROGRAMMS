package ARRAYS;
import java.util.*;
public class CheckSorted {
    public static boolean CheckSorted(int arr[],int n){
        for(int i=0;i<n-1;i++){
            if (arr[i] > arr[i+1]){
                return false;
            }

        }
        return true;
    }
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter size of an array : ");
        int n=scn.nextInt();
        System.out.println("enter array elements ::");
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scn.nextInt();
        }
    boolean bool=CheckSorted(arr,n);
    if(bool){
        System.out.println("array is sorted ");
    }
    else{
        System.out.println("array is not sorted");
    }
     
    }
}
