// Connection code

package unit06_07_tcp_sockets.lab01_connection;

import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Create a ServerSocket using port number 5000
            ServerSocket serverSocket = new ServerSocket(5000);

            // Display message while waiting for client
            System.out.println("Server is waiting for client...");

            // Accept the client's connection
            Socket socket = serverSocket.accept();

            // Display message after successful connection
            System.out.println("Client connected successfully!");

            // Close the socket connection
            socket.close();

            // Close the server socket
            serverSocket.close();

        } catch (Exception e) {
            // Display error message
            System.out.println(e);
        }
    }
}