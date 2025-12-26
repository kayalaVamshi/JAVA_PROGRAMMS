package STRINGS;
import java.util.*;
public class ArrayOfStrings {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        int len=0;
        System.out.println("Enter size of an array :: ");
        int n=scn.nextInt();
        System.out.println("enter string elements into an array ::");
        String arr[]= new String[n];
        for(int i=0;i<n;i++){
            arr[i]=scn.next();

        }
        
        for(int i=0;i<n;i++){
          len=len+arr[i].length();
        }
        System.out.println("the total length of an array is :: "+len);
        
        
    }
}
