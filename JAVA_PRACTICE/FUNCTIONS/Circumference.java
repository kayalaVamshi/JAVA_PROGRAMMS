package FUNCTIONS;
import java.util.*;

public class Circumference {
    public static double CalculateCircumference(float radius){
        return 2*Math.PI*radius;

    }
    public static void main(String args[]){
        System.out.println("Enter the radius of the circle to calculate its circumference:");

        Scanner scn = new Scanner(System.in);
        float radius=scn.nextFloat();
        double cal=CalculateCircumference(radius);
        System.out.println("The circumference of a circle with radius "+radius+" is ::  "+(cal));
    }
}
