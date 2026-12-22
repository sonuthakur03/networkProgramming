// Unit 2 - Lab 07 (Ch 2, Slide 26): Check IPv4 vs IPv6 address version

package unit02_inet_address;

import java.net.*;

public class Lab07_IPVersion {
    public static void main(String[] args) {
        try {
            // Get all IP addresses of Google
            InetAddress[] addresses = InetAddress.getAllByName("google.com");

            // Display all IP addresses
            System.out.println("All IP Addresses of Google:");
            for (InetAddress address : addresses) {
                System.out.println("IP Address: " + address.getHostAddress());

                // Check IPv4
                if (address instanceof Inet4Address) {
                    System.out.println("Address Type: IPv4");
                }
                // Check IPv6
                else if (address instanceof Inet6Address) {
                    System.out.println("Address Type: IPv6");
                }

                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}