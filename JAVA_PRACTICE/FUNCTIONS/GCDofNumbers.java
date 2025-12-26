package FUNCTIONS;
import java.util.*;
public class GCDofNumbers {
public static  int temp;
    public static int GCDOFTWO(int a,int b){
       
        while(b!=0){
     
         temp=b;
        b=a%b;
        a=temp;
            
        
    }
    return a;
}
    


    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        int a=scn.nextInt();
        int b=scn.nextInt();
        int k=GCDOFTWO(a,b);
        System.out.println("The GCD of "+a+" and "+b+" is "+k);


    }

}
