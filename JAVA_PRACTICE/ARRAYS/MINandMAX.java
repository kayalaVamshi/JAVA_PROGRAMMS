package ARRAYS;
import java.util.*;
public class MINandMAX {
    public static void main(String args[]){
        Scanner scn=new Scanner(System.in);
        System.out.println("enter size of ann array : ");
        int n=scn.nextInt();
        System.out.println("enter array elements : ");
        int arr[]= new int[n];
        
        for(int i=0;i<n;i++){
            arr[i]=scn.nextInt();
        }
          int max=arr[0],min=arr[0];
        for(int i=0;i<n;i++){
            if(max<arr[i]){
                max=arr[i];
            }
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println("the maximum element is :"+max);
        System.out.println("the minimum element is :"+min);
    }
    
}
