package FUNCTIONS;
import java.util.*;

public class factorial {
     
    public static long Fact(long n){
        long fact=1;
        if(n==0 ||n==1){
            return 1;
        }
        else{
            for(int i=1;i<=n;i++){
                 fact=fact*i;
            }
            return fact;
        }
    }
    public static void main(String args[]){
        Scanner scn =new Scanner(System.in);
        System.out.println("Enter a number to calculate factorial ");
        long n=scn.nextLong();
        
        System.out.println("Factorial of "+n+"  is :: "+Fact(n));

    }
}
