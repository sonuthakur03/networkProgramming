// Unit 2 - Lab 05 (Ch 5, Slide 22): Network ping using InetAddress.isReachable()

package unit02_inet_address;

import java.net.InetAddress;

public class Lab05_InetAddressPing {

    public static void main(String[] args) {

        String host = "www.google.com";  // Website or IP

        try {
            InetAddress inet = InetAddress.getByName(host);

            // Timeout = 5000 ms (5 seconds)
            boolean status = inet.isReachable(5000);

            if (status) {
                System.out.println(host + " is reachable");
            } else {
                System.out.println(host + " is NOT reachable");
            }

            // Print IP address
            System.out.println("IP Address: " + inet.getHostAddress());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
