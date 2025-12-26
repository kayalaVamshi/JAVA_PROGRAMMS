package FUNCTIONS;
import java.util.*;

public class PrimeNumber {
    
    public static int CheckPrime(int n){
        

        for(int i=2;i<=(int)Math.sqrt(n);i++){
            if(n%i==0){
                return 1;
            }
            
        }
         
            return 0;
        }
    
    public static void main(String args[]){
        System.out.println("Enter a number to check if it is prime:");
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int  ans=CheckPrime(n);
        if(ans==0)
        System.out.println(n+" Is Prime number");
        else
        System.out.println(n+" Is not a prime number");

    }
}
