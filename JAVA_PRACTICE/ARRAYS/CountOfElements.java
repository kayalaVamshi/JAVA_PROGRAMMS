package ARRAYS;
import java.util.*;
public class CountOfElements{

    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter size of array : ");
        int n= scn.nextInt();
        int [] arr=new int[n];
        int c=0;
        for(int i=0;i<n;i++){
            arr[i]=scn.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                c++;
            }
        }
        System.out.println("The number of 1's in the array are : "+c);
    }

}
