package FUNCTIONS;
import java.util.*;

public class MultiplicationTable {
    public static void MultiplicationTable(int n){
        for(int i=1;i<=10;i++){
            System.out.println(n+" * "+i+" = "+(n*i));
        }
    }
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number to generate its multiplication table:");
        int n= scn.nextInt();
    MultiplicationTable(n);    }
    
}
