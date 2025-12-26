package FUNCTIONS;
import java.util.*;

public class CountOFNumbers {
    public static void main(String args[]){

 
         int positives=0, negatives=0, zeroes=0;
         char choice;
        Scanner scn=new Scanner(System.in);
        do{System.out.println("Enter a number ");
            int num=scn.nextInt();
      


            if(num==0){
                zeroes++;
            }
            else if(num>0){
                positives++;
            }
            else{
                negatives++;
            }
            System.out.println("Enter a numer yes(Y/y) :");
            choice=scn.next().charAt(0);
        }
        while (choice == 'y'|| choice =='Y');
 System.out.println("Total positive numbers: " + positives);
        System.out.println("Total negative numbers: " + negatives);
        System.out.println("Total zeroes: " + zeroes);
        
        scn.close();

    }

    
    
}
