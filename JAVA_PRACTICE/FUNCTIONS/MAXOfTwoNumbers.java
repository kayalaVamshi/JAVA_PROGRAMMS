package FUNCTIONS;
import java.util.*;
public class MAXOfTwoNumbers {
    public static int MAXOfTwo(int x,int y){
        if(x>y){
            return x;
        }
        else{
            return y;
        }
    }
    
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter first number ::");
        int x=scn.nextInt();
        System.out.println("enter second number ::");
        int y=scn.nextInt();
        int large=MAXOfTwo(x,y);
        System.out.println(large+"  is the larger number.");

    }
}
