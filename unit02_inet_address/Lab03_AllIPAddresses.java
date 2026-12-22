// Unit 2 - Lab 03 (Ch 2, Slide 15): Find all IP addresses using getAllByName()

package unit02_inet_address;

import java.net.*;

public class Lab03_AllIPAddresses {
    public static void main(String[] args) {
        try {
            // Specify the host name
            String host = "google.com";

            // Get all IP addresses of the host
            InetAddress[] addresses = InetAddress.getAllByName(host);

            // Display host name
            System.out.println("Host Name: " + host);

            // Display all IP addresses
            System.out.println("IP Addresses:");

            // Loop through all addresses
            for (InetAddress address : addresses) {
                // Display each IP address
                System.out.println(address.getHostAddress());
            }

        } catch (Exception e) {
            // Display error message
            System.out.println("Error: " + e);
        }
    }
}
