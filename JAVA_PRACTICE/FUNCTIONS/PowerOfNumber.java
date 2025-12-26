package FUNCTIONS;
import java.util.*;

public class PowerOfNumber {
    public static int result=1;
    public static int CalPower(int base,int exponent){
        for(int i=1;i<=exponent;i++){
            result=result*base;

        }
        return result;
    }
    

    public static void main(String args[]){
      
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the base  to calculate power:");
        int base=scn.nextInt();
        System.out.println("Enter the exponent:");
        int exponent=scn.nextInt();
        System.out.println("Calculating " + base + " raised to the power of " + exponent + "  is "+CalPower(base,exponent));

    }
}
