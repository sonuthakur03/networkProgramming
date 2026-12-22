// 4. Multithreaded TCP Server: Multiply two numbers from multiple clients

package unit07_multithreaded_tcp.lab04_multiplication;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 5004;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Multithreaded Multiplication Server listening on port " + port + "...");

            int clientCount = 0;
            while (true) {
                Socket clientSocket = serverSocket.accept();
                clientCount++;
                System.out.println("Client " + clientCount + " connected: " + clientSocket.getRemoteSocketAddress());
                new Thread(new ClientHandler(clientSocket, clientCount)).start();
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    private static class ClientHandler implements Runnable {
        private final Socket socket;
        private final int clientId;

        ClientHandler(Socket socket, int clientId) {
            this.socket = socket;
            this.clientId = clientId;
        }

        @Override
        public void run() {
            try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
            ) {
                String line1 = in.readLine();
                String line2 = in.readLine();

                if (line1 != null && line2 != null) {
                    int num1 = Integer.parseInt(line1.trim());
                    int num2 = Integer.parseInt(line2.trim());
                    long product = (long) num1 * num2;
                    System.out.println("[Client " + clientId + "] " + num1 + " * " + num2 + " = " + product);
                    out.println("Product = " + product);
                }
            } catch (NumberFormatException e) {
                try {
                    new PrintWriter(socket.getOutputStream(), true).println("Invalid number format.");
                } catch (IOException ignored) {
                }
            } catch (IOException e) {
                System.out.println("Client " + clientId + " error: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                } catch (IOException ignored) {
                }
                System.out.println("Client " + clientId + " disconnected.");
            }
        }
    }
}
