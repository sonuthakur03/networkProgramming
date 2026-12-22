// Sending Message through socket programming

package unit06_07_tcp_sockets.lab02_send_message;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Create a server socket listening on port 6666
            ServerSocket ss = new ServerSocket(6666);
            System.out.println("Server is waiting for client connection...");

            // Establish connection with the client
            Socket s = ss.accept();
            System.out.println("Client connected!");

            // Read the message sent from the client using BufferedReader
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            String str = in.readLine();

            System.out.println("Message from client: " + str);

            // Close connections
            in.close();
            s.close();
            ss.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}