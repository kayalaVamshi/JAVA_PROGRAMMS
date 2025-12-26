package STRINGS;
import java.util.*;

public class ReplaceofCharacter {
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter thr string :");
        String str=scn.nextLine();
        String result="";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='e'){
                result+='i';

            }
        else{
            result+= str.charAt(i);
        }
        }
        System.out.println(result);
    }
}
