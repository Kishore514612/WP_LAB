import java.util.*;

public class circle{

    static final double PI= 3.14;

    static double perimeter(double radius) {
        return 2 * PI * radius;
    }

    // Function to calculate area
    static double area(double radius) {
        return PI * radius * radius;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        double radius = sc.nextDouble();

        System.out.println("Perimeter = " + perimeter(radius));
        System.out.println("Area = " + area(radius));

        sc.close();
    }
}