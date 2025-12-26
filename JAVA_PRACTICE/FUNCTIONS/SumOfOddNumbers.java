package FUNCTIONS;
import java.util.*;

public class SumOfOddNumbers {
    public static int  SumOfOdds(int n){
        int p=(2*n)-1;
        int k=(1+p)/2;
        return k*n;


    }
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number to calculate the sum of odd numbers up to that number:");
        int n=scn.nextInt();
        int sum=SumOfOdds(n);
        System.out.println("The sum of odd numbers up to "+n+" is ::"+sum);


    }
}
