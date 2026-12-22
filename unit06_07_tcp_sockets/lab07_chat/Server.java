// Two-way console chat application

package unit06_07_tcp_sockets.lab07_chat;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server is waiting for client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            Scanner sc = new Scanner(System.in);

            while (true) {
                // Read message from client
                String clientMessage = input.readLine();
                if (clientMessage == null || clientMessage.equalsIgnoreCase("exit")) {
                    System.out.println("Client ended the chat.");
                    break;
                }
                System.out.println("Client: " + clientMessage);

                // Take reply from server console
                System.out.print("Server: ");
                String servermessage = sc.nextLine();

                // Send reply to client
                output.println(servermessage);

                // Stop chat if server types "exit"
                if (servermessage.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            // Clean up resources
            input.close();
            output.close();
            socket.close();
            serverSocket.close();
            sc.close();
            System.out.println("Chat ended.");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
