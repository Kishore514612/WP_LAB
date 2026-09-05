import java.net.*;

public class WeatherServer {

    public static void main(String[] args) {

        try {
            DatagramSocket socket = new DatagramSocket(5000);

            byte[] buffer = new byte[1024];

            System.out.println("Weather Server Started...");
            System.out.println("Waiting for weather data...");

            while (true) {

                DatagramPacket packet =
                        new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                String message =
                        new String(
                                packet.getData(),
                                0,
                                packet.getLength()
                        );

                System.out.println("Received: " + message);

                // Send the received data back to client
                byte[] response = message.getBytes();

                DatagramPacket responsePacket =
                        new DatagramPacket(
                                response,
                                response.length,
                                packet.getAddress(),
                                packet.getPort()
                        );

                socket.send(responsePacket);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}