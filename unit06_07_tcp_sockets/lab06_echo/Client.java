// Echo client and server

package unit06_07_tcp_sockets.lab06_echo;

import java.net.*;
import java.io.*;
import java.util.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to server running on localhost at port 6000
            Socket socket = new Socket("localhost", 6000);

            // Display connection success
            System.out.println("Connected to server.");

            // Create input stream to receive message from server
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Create output stream to send message to server
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            // Create scanner to take input from keyboard
            Scanner sc = new Scanner(System.in);

            // Variable to store message
            String message;

            // Continuously send messages
            while (true) {
                // Ask user to enter a message
                System.out.print("Enter message: ");

                // Read message from keyboard
                message = sc.nextLine();

                // Send message to server
                output.println(message);

                // Receive the same message from server
                String response = input.readLine();

                // Display echoed message
                System.out.println("Echo from Server: " + response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
