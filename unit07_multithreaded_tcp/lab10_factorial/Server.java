// 10. Multithreaded TCP Server: Find the factorial of a number

package unit07_multithreaded_tcp.lab10_factorial;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 5010;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Multithreaded Factorial Server listening on port " + port + "...");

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

    private static long calculateFactorial(int n) {
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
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
                    if (number < 0) {
                        System.out.println("[Client " + clientId + "] Negative input: " + number);
                        out.println("Error: Factorial is not defined for negative numbers.");
                    } else if (number > 20) {
                        System.out.println("[Client " + clientId + "] Input too large for long: " + number);
                        out.println("Error: Please enter a number between 0 and 20.");
                    } else {
                        long fact = calculateFactorial(number);
                        System.out.println("[Client " + clientId + "] Factorial of " + number + " = " + fact);
                        out.println("Factorial of " + number + " = " + fact);
                    }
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
