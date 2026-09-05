import java.net.*;
import java.util.Scanner;

public class WeatherClient {

    public static void main(String[] args) {

        try {
            DatagramSocket socket = new DatagramSocket();

            Scanner scanner = new Scanner(System.in);

            InetAddress serverAddress =
                    InetAddress.getByName("localhost");

            while (true) {

                System.out.print("Enter temperature: ");
                String temperature = scanner.nextLine();

                System.out.print("Enter humidity: ");
                String humidity = scanner.nextLine();

                String message =
                        "Temperature: " + temperature +
                        "°C, Humidity: " + humidity + "%";

                byte[] data = message.getBytes();

                DatagramPacket packet =
                        new DatagramPacket(
                                data,
                                data.length,
                                serverAddress,
                                5000
                        );

                socket.send(packet);

                // Receive response from server
                byte[] buffer = new byte[1024];

                DatagramPacket responsePacket =
                        new DatagramPacket(
                                buffer,
                                buffer.length
                        );

                socket.receive(responsePacket);

                String response =
                        new String(
                                responsePacket.getData(),
                                0,
                                responsePacket.getLength()
                        );

                System.out.println("\nWeather Update: " + response);
                System.out.println();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}