import java.io.*;
import java.net.*;
import java.util.*;

public class AuctionServer {

    static int highestBid = 0;
    static List<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(6000);

            System.out.println("Auction Server Started...");

            while (true) {
                Socket socket = serverSocket.accept();

                System.out.println("Client connected.");

                ClientHandler handler = new ClientHandler(socket);
                handler.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static synchronized void broadcast(String message) {
        for (PrintWriter client : clients) {
            client.println(message);
        }
    }

    static class ClientHandler extends Thread {

        Socket socket;
        PrintWriter out;
        BufferedReader in;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                out = new PrintWriter(socket.getOutputStream(), true);

                synchronized (clients) {
                    clients.add(out);
                }

                out.println("Current highest bid: " + highestBid);

                String message;

                while ((message = in.readLine()) != null) {

                    int bid = Integer.parseInt(message);

                    synchronized (AuctionServer.class) {

                        if (bid > highestBid) {
                            highestBid = bid;

                            broadcast(
                                "New highest bid: " + highestBid
                            );
                        } else {
                            out.println(
                                "Bid rejected. Current highest bid: "
                                + highestBid
                            );
                        }
                    }
                }

            } catch (Exception e) {
                System.out.println("Client disconnected.");
            }
        }
    }
}