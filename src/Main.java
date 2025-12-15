import java.awt.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to line comparison");

        // creating a reference of main class
        Main m1 = new Main();
        Line l1 = new Line(m1.getPoint(),m1.getPoint());

        l1.calculateLength();
        Line l2 = new Line(m1.getPoint(),m1.getPoint());

        l2.calculateLength();;


        //-------UC2-----------------------
        if(l1.length > l2.length){
            System.out.println("Line 1 is larger");
        }
        else if(l1.length < l2.length){
            System.out.println("Line 2 is larger");
        }
        else{
            System.out.println("Both are equal");
        }


        //---------uc3---------
        int result = l1.compareTo(l2);
        if (result > 0) {
            System.out.println("Line 1 is GREATER than Line 2");
        } else if (result < 0) {
            System.out.println("Line 1 is LESS than Line 2");
        } else {
            System.out.println("Both lines are EQUAL");
        }
    }

    public static Point getPoint(){
        Scanner sc  = new Scanner(System.in);

        System.out.println("Enter x coordinate: ");
        double x = sc.nextDouble();

        System.out.println("Enter y coordinate:");
        double y = sc.nextDouble();

        return new Point(x,y); // constructor  = special method
    }
}
