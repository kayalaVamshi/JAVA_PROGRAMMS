package FUNCTIONS;
import java.util.*;

public class VoteEligibility {
    public static boolean CheckEligibility(int age){
        if(age>=18){
            return true;
        }
        else{
            return false;
        }
      
        

    }
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter your age to check if you are eligible to vote:");
        int age=scn.nextInt();
        boolean bool=CheckEligibility(age);

        if(bool){
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are not eligible to vote.");
        }
    }
    
}
