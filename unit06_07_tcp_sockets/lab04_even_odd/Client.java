// Odd and even

package unit06_07_tcp_sockets.lab04_even_odd;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String hostname = "localhost";
        int port = 5000;

        try (Socket socket = new Socket(hostname, port)) {
            // Read input number from user
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter an integer number to send to server: ");
            int number = scanner.nextInt();

            // Send the number to the server
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            writer.println(number);

            // Receive the response from the server
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String response = reader.readLine();

            System.out.println("lab1.Server response: " + response);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}