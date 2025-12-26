package FUNCTIONS;
import java.util.*;
public class Sum {
   public static int Sum(int num1,int num2){
            int add=num1+num2;
            return add;
        }
    public static void main(String args[]){

       
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter Number 1  :");
        int num1=scn.nextInt();
        System.out.println("Enter Number 2  :");
        int num2=scn.nextInt();

        System.out.println("SUM OF NUMBERS IS ::"+Sum(num1,num2));
    }
}
