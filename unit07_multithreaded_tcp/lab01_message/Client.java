// 1. Multithreaded TCP Client: Send messages to the server

package unit07_multithreaded_tcp.lab01_message;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 5001;

        try (
            Socket socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.println("Connected to server on port " + port + ". Type 'exit' to quit.");

            while (true) {
                System.out.print("Enter message: ");
                String message = sc.nextLine();
                out.println(message);

                String response = in.readLine();
                if (response != null) {
                    System.out.println(response);
                }

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
