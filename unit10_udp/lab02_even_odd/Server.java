package unit10_udp.lab02_even_odd;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Server {
    public static void main(String[] args) {
        try {
            DatagramSocket serverSocket = new DatagramSocket(12345);
            System.out.println("UDP Server is running....");

            byte[] receiveBuffer = new byte[1024];

            while (true) {
                // Receive packet from client
                DatagramPacket receivePacket = new DatagramPacket(
                        receiveBuffer, receiveBuffer.length
                );
                serverSocket.receive(receivePacket);

                // Extract the actual data received (trim to avoid extra spaces)
                String receivedData = new String(
                        receivePacket.getData(), 0, receivePacket.getLength()
                );

                int number = Integer.parseInt(receivedData);

                String result = (number % 2 == 0) ? "Even" : "Odd";

                // Send result back to client
                byte[] sendBuffer = result.getBytes();

                // Create the send packet with the correct address and port of the client
                DatagramPacket sendPacket = new DatagramPacket(
                        sendBuffer,
                        sendBuffer.length,
                        receivePacket.getAddress(),
                        receivePacket.getPort()
                );

                serverSocket.send(sendPacket);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}