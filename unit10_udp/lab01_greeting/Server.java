package unit10_udp.lab01_greeting;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Server {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        // create datagramsocket connection....
        DatagramSocket socket = new DatagramSocket(7000);
        System.out.println("Server is listening on " + socket.getPort());

        // receive request from client....
        byte[] bytes = new byte[256];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);
        socket.receive(packet);

        //prepare message for client...
        InetAddress address = packet.getAddress();
        int port = packet.getPort();

        String s = "hello client, k xa khaber?";
        // converting string into bytes...
        bytes = s.getBytes();
        // send message to client...
        packet = new DatagramPacket(bytes, bytes.length, address, port);
        socket.send(packet);

        socket.close();
    }
}