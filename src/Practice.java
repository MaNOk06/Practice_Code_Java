import java.util.Scanner;

public class Practice {
    public static void main(String[] args){

        double area;

        Scanner inputScanner = new Scanner(System.in);
        System.out.println("Enter the radius; ");

        // Use nextLine for strings
        double radius = inputScanner.nextDouble();
        area = radius * radius * 3.142;

        System.out.println("The area for the circle of radius " + radius + " is " + area);
    }
}