import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Prog2 {
    public static void main(String[] args) {

        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                // Convert lowercase characters to uppercase
                line = line.toUpperCase();

                writer.write(line);
                writer.newLine();
            }

            System.out.println("File successfully copied in uppercase.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}