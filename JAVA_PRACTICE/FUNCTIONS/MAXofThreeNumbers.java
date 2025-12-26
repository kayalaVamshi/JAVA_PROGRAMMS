package FUNCTIONS;
import java.util.*;
public class MAXofThreeNumbers {
    public static void Maximum(int a,int b,int c){
       if(a>b && a>c){
        System.out.println(a+" is the largest number.");
       }
       else if(b>c){
        System.out.println(b+" is the largest number.");
       }
       else
       {
        System.out.println(c+" is the largest number.");
       }
    }
    @Override
    public boolean equals(Object obj) {
        // TODO Auto-generated method stub
        return super.equals(obj);
    }
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter  first  number  ::");
        int a=scn.nextInt();
        System.out.println("Enter  second number  :: ");
        int b=scn.nextInt();
        System.out.println("Enter  third  number  ::");
        int c=scn.nextInt();
        Maximum(a,b,c);
        ;
    }
}
