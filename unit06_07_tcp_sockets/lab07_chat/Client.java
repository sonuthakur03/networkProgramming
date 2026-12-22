// Two-way console chat application

package unit06_07_tcp_sockets.lab07_chat;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to server on localhost and port 5000
            Socket socket = new Socket("127.0.0.1", 5000);
            System.out.println("Connected to the chat server.");

            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            Scanner sc = new Scanner(System.in);

            while (true) {
                // Send message to server
                System.out.print("Client: ");
                String clientMessage = sc.nextLine();
                output.println(clientMessage);

                if (clientMessage.equalsIgnoreCase("exit")) {
                    break;
                }

                // Read reply from server
                String serverMessage = input.readLine();
                if (serverMessage == null || serverMessage.equalsIgnoreCase("exit")) {
                    System.out.println("Server ended the chat.");
                    break;
                }
                System.out.println("Server: " + serverMessage);
            }

            // Clean up resources
            input.close();
            output.close();
            socket.close();
            sc.close();
            System.out.println("Chat ended.");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
