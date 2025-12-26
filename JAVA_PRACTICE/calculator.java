import java.util.*;

public class calculator {
    public static void main(String args[]){
        Scanner scn=new Scanner(System.in);
        int a,b;
        System.out.println("Enter number 1");
        a=scn.nextInt();
        System.out.println("Enter number 2");
        b=scn.nextInt();
        System.out.println("Enter the operation you want to perform (+, -, *, /):");
        scn.nextLine(); // Consume the newline character left by nextInt

        String operation=scn.nextLine();
        
        switch(operation){
            case "+":System.out.println("The sum is :  "+(a+b));
                     break;
            case "-":System.out.println("The difference is :  "+(a-b));
                    break;
            case "*":System.out.println("The product is :   "+(a*b));
                    break;
            case "/":System.out.println("The division is :   "+(a/b));
                    break;
            default:System.out.println("Invalid operation. Please enter +, -, *, or /.");
                     break;

        }



    }
}

