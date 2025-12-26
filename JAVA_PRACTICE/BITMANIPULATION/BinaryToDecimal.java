package BITMANIPULATION;
import java.util.*;
public class BinaryToDecimal {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the binary number to decimal number : ");
        String binary = scn.nextLine();
        int decimal=0;
        int power=0;
        for(int i=binary.length()-1;i>=0;i--){
            if(binary.charAt(i)=='1'){
                decimal+=Math.pow(2,power);
            }
            power++;

        }
        System.out.println("the decimal number is :: "+decimal);

        
        System.out.println(Integer.parseInt(binary,2));//INBUILT FUNCTION


    }
    
    
}
