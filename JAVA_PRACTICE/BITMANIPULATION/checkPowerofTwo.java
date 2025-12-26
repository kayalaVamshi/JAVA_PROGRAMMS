package BITMANIPULATION;
import java.util.*;
public class checkPowerofTwo {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter number to check power of two or not : ");
        int num = scn.nextInt();
        if( (num & (num-1) )==0){
            System.out.println("The number "+num+" is power of two(2)");

        }
        else{
            System.out.println("The numer "+num+" is not power of two(2)");
        }

    }
    

}
