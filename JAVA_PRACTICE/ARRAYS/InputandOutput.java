package ARRAYS;
import java.util.*;
public class InputandOutput {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter size of the array : ");
        int n=scn.nextInt();
        System.out.println("Enter array elements ");
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            array[i]=scn.nextInt();
        } 
        System.out.println("The array elements are ::");
        for(int i=0;i<n;i++){
            System.out.print(array[i]+" ");
        }
    }
  
}
