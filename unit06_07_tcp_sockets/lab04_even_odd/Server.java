// Odd and even

package unit06_07_tcp_sockets.lab04_even_odd;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 5000;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("lab1.Server is listening on port " + port);

            // Accept client connection
            Socket socket = serverSocket.accept();
            System.out.println("lab1.Client connected.");

            // Read the number sent from the client
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String inputStr = reader.readLine();
            int number = Integer.parseInt(inputStr);
            System.out.println("Received number from client: " + number);

            // Check if even or odd
            String result;
            if (number % 2 == 0) {
                result = number + " is Even.";
            } else {
                result = number + " is Odd.";
            }

            // Send the result back to the client
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            writer.println(result);

            // Close connection
            socket.close();
            System.out.println("Connection closed.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}