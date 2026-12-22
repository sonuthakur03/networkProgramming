// 5. Multithreaded TCP Client: Send two numbers to divide

package unit07_multithreaded_tcp.lab05_division;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 5005;

        try (
            Socket socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner sc = new Scanner(System.in)
        ) {
            System.out.print("Enter dividend: ");
            double num1 = sc.nextDouble();
            System.out.print("Enter divisor: ");
            double num2 = sc.nextDouble();

            out.println(num1);
            out.println(num2);

            String response = in.readLine();
            System.out.println("Server response: " + response);
        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
