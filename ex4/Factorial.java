import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        while (true) {

            System.out.print("Enter an integer (-1 to quit): ");
            int n = scan.nextInt();

            if (n == -1)
                break;

            try {
                int result = MathUtils.factorial(n);
                System.out.println("Factorial = " + result);
            }
            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scan.close();
    }
}