package BITMANIPULATION;
import java.util.*;

public class TogglingBit {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the number :: ");
        int n = scn.nextInt();
        System.out.println("Get the position to change toggle bit :: ");
        int pos=scn.nextInt();
        int b= (1<<pos);
        System.out.println("The number after toogle the bit :: "+(b|n));


    }
}
