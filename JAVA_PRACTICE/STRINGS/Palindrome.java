package STRINGS;
import java.util.*;
public class Palindrome {
    public static void main(String args[]){
        Scanner scn =new Scanner(System.in);
        System.out.println("Enter a string :: ");
        String str=scn.nextLine();
        int n=str.length();
        boolean ispalindrome=true;

        for(int i=0;i<n/2;i++){
            if(str.charAt(i)!=(str.charAt(n-1-i))){
                ispalindrome=false;
                break;

            }
        }
        if(ispalindrome){
            System.out.println(str+"  is a palindrome.");
        }
        else{
            System.out.println(str+ "  is not a palindrome .");
        }


    }
    
}
