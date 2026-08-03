import java.io.*;
import java.util.Scanner;

public class Warning {

    public static void main(String[] args) {

        try {

            Scanner scan = new Scanner(new File("students.txt"));
            PrintWriter outFile = new PrintWriter(new FileWriter("warning.dat"));

            while (scan.hasNext()) {

                String name = scan.next();
                int hours = Integer.parseInt(scan.next());
                double qualityPoints = Double.parseDouble(scan.next());

                double gpa = qualityPoints / hours;

                boolean warning = false;

                if (hours < 30 && gpa < 1.5)
                    warning = true;
                else if (hours < 60 && gpa < 1.75)
                    warning = true;
                else if (hours >= 60 && gpa < 2.0)
                    warning = true;

                if (warning) {
                    outFile.println(name + " " + hours + " " + gpa);
                }
            }

            outFile.close();
            scan.close();

            System.out.println("Warning list created successfully.");

        }

        catch (FileNotFoundException e) {
            System.out.println("Error: Input file not found.");
        }

        catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format in the input file.");
        }

        catch (IOException e) {
            System.out.println("Error: Problem while reading or writing the file.");
        }

    }
}