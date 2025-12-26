package BITMANIPULATION;
import java.util.*;
public class BitWiseOperators {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter two numbers to perform bitwise operations :: ");
        int a=scn.nextInt();
        int b=scn.nextInt();

        System.out.println("using AND operation A & B = "+ (a & b));
        System.out.println("using OR operation  A | B = "+(a|b));
        System.out.println("using XOR operation A ^ B = "+(a ^ b));
        System.out.println("using Ones Complement operator ~(A) = "+( ~a));
        System.out.println("using left shift A<<2 = "+(a<<2));
        System.out.println("using right shift A>>2 = "+(a>>2));
        

    }
}
