package STRINGS;
import java.util.*;
public class ReverseOfString {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a string ");
        String str=scn.nextLine();
        String temp="";
        for(int i=str.length()-1;i>=0;i--){
            temp+=str.charAt(i);
            

        }
        System.out.println("the reverse of string is : "+temp);

    
    if(temp.equals(str))
{
    System.out.println( str +"is a Palindrome .");
}   
else{
  System.out.println(str +" is not a Palindrome.");
} 
    }
}
