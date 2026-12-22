// Connection Code
package unit06_07_tcp_sockets.lab01_connection;

import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to the server using IP address and port number
            Socket socket = new Socket("localhost", 5000);

            // Display message after successful connection
            System.out.println("Connected to server successfully!");

            // Close the socket connection
            socket.close();

        } catch (Exception e) {
            // Display error message
            System.out.println(e);
        }
    }
}