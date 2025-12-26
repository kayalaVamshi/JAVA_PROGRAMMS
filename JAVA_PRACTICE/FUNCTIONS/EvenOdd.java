package FUNCTIONS;
import java.util.*;
public class EvenOdd{
    public static int CheckEvenOdd(int n){
        if(n%2==0){
            return 0;
        }
        else{
            return 1;
        }

    }
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number to check if it is even or odd:");
        int n=scn.nextInt();
        int ans=CheckEvenOdd(n);
        if(ans==0){
            System.out.println(n+" is an  Even number.");
        }
        else{
            System.out.println(n+" is an  ODD number.");
        }
       
    }
    
}
