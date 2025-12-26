package FUNCTIONS;
import java.util.*;

public class FibonacciSeries {

     public static int a=0,b=1,c;
    public static void CalFibonacci(int a,int b,int n){
        System.out.println("The Fibonacci Series is :::");
        for(int i=1;i<=n;i++){
        System.out.print(a+" ");
        c=a+b;
        b=a;
        a=c;

        }
        


    }
    public static void main(String args[]){

        Scanner scn =new Scanner(System.in);
        System.out.println("Enter the number of terms in the Fibonacci series:");
        int n=scn.nextInt();
        int a=0,b=1,c;
       CalFibonacci(a,b,n);

    }
    
}
