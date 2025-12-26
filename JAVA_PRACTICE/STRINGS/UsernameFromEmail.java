package STRINGS;
import java.util.*;

public class UsernameFromEmail {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        String username="";
        System.out.println("Enter Email of the Person  ::");
        String email=scn.nextLine();
        for(int i=0;i<email.length();i++){
            if(email.charAt(i)=='@'){
                break;
            }
            else{
                username+=email.charAt(i);
            }
        }
        System.out.println("The Username of Person is : "+username);
    }
}
