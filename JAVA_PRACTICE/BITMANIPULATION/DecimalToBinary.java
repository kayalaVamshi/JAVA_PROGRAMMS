package BITMANIPULATION;
import java.util.*;
public class DecimalToBinary {
     public static void DecimaltoBinary(int n,StringBuilder sb){
            int temp=n;
            
            while(temp>0){
           sb.insert(0,temp%2);
           temp=temp/2;
        }
        System.out.println("The binary number of "+n+" is "+sb);
    }
    public static void main(String args[]){

        
        Scanner scn = new Scanner(System.in);

        StringBuilder sb= new StringBuilder();
        System.out.println("enter decimal number to convert into binary system : ");
        int n=scn.nextInt();
        DecimaltoBinary(n,sb);
        System.out.println(Integer.toBinaryString(n));//INBUILT FUNCTION TO CONVERT DECIMAL TO BINARY


    }
    
}
