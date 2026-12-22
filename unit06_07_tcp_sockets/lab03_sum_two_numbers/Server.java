// Sum of 2 integers

package unit06_07_tcp_sockets.lab03_sum_two_numbers;

import java.net.*;
import java.io.*;

public class Server {

    public static void main(String[] args) {

        try {
            // Create server on port 6000
            ServerSocket serverSocket = new ServerSocket(6000);

            System.out.println("lab1.Server started...");
            System.out.println("Waiting for client...");

            // Accept client connection
            Socket socket = serverSocket.accept();

            System.out.println("lab1.Client connected.");

            // Create input stream to receive numbers
            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            // Create output stream to send result
            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true
            );

            // Receive first number
            int num1 = Integer.parseInt(input.readLine());

            // Receive second number
            int num2 = Integer.parseInt(input.readLine());

            // Calculate sum
            int result = num1 + num2;

            // Display numbers and result
            System.out.println("First number: " + num1);
            System.out.println("Second number: " + num2);
            System.out.println("Result: " + result);

            // Send result to client
            output.println("Sum = " + result);

            // Close connections
            input.close();
            output.close();
            socket.close();
            serverSocket.close();

            System.out.println("lab1.Server closed.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}