// 8. Multithreaded TCP Server: Find the square of a number

package unit07_multithreaded_tcp.lab08_square;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 5008;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Multithreaded Square Server listening on port " + port + "...");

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
                String line = in.readLine();

                if (line != null) {
                    int number = Integer.parseInt(line.trim());
                    long square = (long) number * number;
                    System.out.println("[Client " + clientId + "] Square of " + number + " = " + square);
                    out.println("Square of " + number + " = " + square);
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
