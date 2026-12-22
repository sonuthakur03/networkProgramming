// Factorial of the number

package unit06_07_tcp_sockets.lab05_factorial;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 6789;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is listening on port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("New client connected");

                InputStream input = socket.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(input));

                OutputStream output = socket.getOutputStream();
                PrintWriter writer = new PrintWriter(output, true);

                // Read the number sent by the client
                String text = reader.readLine();
                if (text != null) {
                    int number = Integer.parseInt(text);
                    System.out.println("Received number: " + number);

                    // Calculate factorial
                    long factorial = calculateFactorial(number);

                    // Send the result back to the client
                    writer.println(factorial);
                }

                socket.close();
                System.out.println("Client disconnected\n");
            }
        } catch (IOException ex) {
            System.out.println("Server exception: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private static long calculateFactorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}