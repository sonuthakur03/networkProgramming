package unit10_udp.lab02_even_odd;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("127.0.0.111");
            int port = 12345;

            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter a number: ");
            String number = scanner.nextLine();

            // Send number to server
            byte[] sendBuffer = number.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(
                    sendBuffer, sendBuffer.length, serverAddress, port
            );
            clientSocket.send(sendPacket);

            // Receive response from server
            byte[] receiveBuffer = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(
                    receiveBuffer, receiveBuffer.length
            );
            clientSocket.receive(receivePacket);

            String result = new String(receivePacket.getData());

            System.out.println("The number is " + result);

            clientSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}