// Sending Message through socket programming

package unit06_07_tcp_sockets.lab02_send_message;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to the server running on localhost at port 6666
            Socket s = new Socket("localhost", 6666);

            // Send a message to the server using PrintWriter
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            out.println("Hello from the client!");

            // Close connections
            out.close();
            s.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}