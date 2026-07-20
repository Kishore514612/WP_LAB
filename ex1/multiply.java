import java.util.*;

public class multiply{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("ENter num-1: ");
        double num1 = input.nextInt();
        System.out.print("Enter num-2: ");
        double num2 = input.nextDouble();

        double prod = num1*num2;

        System.out.println("The product of two entered numbers is: " + prod);

        input.close();
    }
}