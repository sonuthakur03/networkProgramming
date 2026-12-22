// Sum of 2 integers

package unit06_07_tcp_sockets.lab03_sum_two_numbers;

import java.net.*;
import java.io.*;
import java.util.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to server on port 6000
            Socket socket = new Socket("localhost", 6000);

            // Create Scanner to take input
            Scanner sc = new Scanner(System.in);

            // Create output stream to send numbers
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            // Take first number
            System.out.print("Enter first number: ");
            int num1 = sc.nextInt();

            // Take second number
            System.out.print("Enter second number: ");
            int num2 = sc.nextInt();

            // Send first number
            output.println(num1);

            // Send second number
            output.println(num2);

            // Create input stream to receive result
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Receive result from server
            String result = input.readLine();

            // Display result
            System.out.println("lab1.Server says: " + result);

            // Close connections
            input.close();
            output.close();
            socket.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}