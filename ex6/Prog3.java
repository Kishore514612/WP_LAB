import java.io.*;

public class Prog3 {

    public static void main(String[] args) {

        String inputFile = "server.log";
        String outputFile = "error_logs.txt";

        int errorCount = 0;

        try (
            BufferedReader reader =
                new BufferedReader(new FileReader(inputFile));

            BufferedWriter writer =
                new BufferedWriter(new FileWriter(outputFile))
        ) {

            String line;

            // Read the log file line by line
            while ((line = reader.readLine()) != null) {

                // Check whether the line contains "ERROR"
                if (line.contains("ERROR")) {

                    // Write the error line to output file
                    writer.write(line);
                    writer.newLine();

                    errorCount++;
                }
            }

            System.out.println("Processing completed.");
            System.out.println("Total ERROR lines found: " + errorCount);
            System.out.println("ERROR lines written to: " + outputFile);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}