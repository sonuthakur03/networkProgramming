// Echo client and server

package unit06_07_tcp_sockets.lab06_echo;

import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Create server socket listening on port 6000
            ServerSocket serverSocket = new ServerSocket(6000);
            System.out.println("Echo Server is running and waiting for connection...");

            // Accept client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            // Create input stream to read messages from client
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Create output stream to send messages back to client
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            String message;

            // Continuously read messages from client and echo them back
            while ((message = input.readLine()) != null) {
                System.out.println("Received from client: " + message);
                output.println(message);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
