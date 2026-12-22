package unit10_udp.lab01_greeting;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        // 1. create datagramsocket object....
        DatagramSocket socket = new DatagramSocket();
        // sending data in bytes array...
        byte[] bytes = new byte[256];
        InetAddress address = InetAddress.getByName("localhost");
        // send request to server using datagram packet....
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, address, 7000);
        // send....
        socket.send(packet);

        // read response from server...
        socket.receive(packet);

        // displaying response

        String received = new String(packet.getData());
        System.out.println("Server says: " + received);
        // close socket...
        socket.close();
    }
}
