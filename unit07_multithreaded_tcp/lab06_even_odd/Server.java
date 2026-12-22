// 6. Multithreaded TCP Server: Check whether a number is even or odd

package unit07_multithreaded_tcp.lab06_even_odd;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 5006;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Multithreaded Even/Odd Server listening on port " + port + "...");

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
                    String result = (number % 2 == 0) ? "Even" : "Odd";
                    System.out.println("[Client " + clientId + "] " + number + " is " + result);
                    out.println(number + " is " + result + ".");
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
