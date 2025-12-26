package BITMANIPULATION;
import java.util.*;
public class CountOfOnesInBinary {

    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter a number to count 1's in binary system : ");
        int num = scn.nextInt();
        int count=0;
        while(num!=0){
            if( (num & 1)==1 ){
                count++;
            }
            num=num>>1;
        }
        System.out.println("The no 1's in number is :: "+count);

    }
    
}
