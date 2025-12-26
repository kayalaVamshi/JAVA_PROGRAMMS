package FUNCTIONS;
import java.util.*;

public class Product {
    public static int  product(int a, int b){
        int k=a*b;
        return k;
    }
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter two numbers to multiply:");
        int a=scn.nextInt();
        int b= scn.nextInt();
        System.out.println("The product of numbers is ::"+product(a,b));
    }
}
