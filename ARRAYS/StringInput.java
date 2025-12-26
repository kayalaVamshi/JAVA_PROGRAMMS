package ARRAYS;
import java.util.*;
public class StringInput {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter size of an array :: ");
        int n=scn.nextInt();
        System.out.println("Enter "+n+" names into array : ");
        String[] strarray=new String[n];
        for(int i=0;i<n;i++){
            strarray[i]=scn.next();
        }
        System.out.print("The array elements are ::");
        for(int i=0;i<n;i++){
            System.out.print(strarray[i]+"");
        }
           
    }
}
