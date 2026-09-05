import java.io.*;
import java.net.*;
import java.util.*;

public class AuctionClient {

    public static void main(String[] args) {

        try {
            Socket socket = new Socket("localhost", 6000);

            BufferedReader serverInput =
                    new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));

            PrintWriter serverOutput =
                    new PrintWriter(socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);

            Thread listener = new Thread(() -> {
                try {
                    String message;

                    while ((message = serverInput.readLine()) != null) {
                        System.out.println("\n" + message);
                    }

                } catch (Exception e) {
                    System.out.println("Disconnected from server.");
                }
            });

            listener.start();

            while (true) {
                System.out.print("Enter your bid: ");

                int bid = scanner.nextInt();

                serverOutput.println(bid);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}