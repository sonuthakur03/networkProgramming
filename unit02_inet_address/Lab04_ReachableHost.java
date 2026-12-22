// Unit 2 - Lab 04 (Ch 2, Slide 17): Check host reachability using isReachable()

package unit02_inet_address;

import java.net.*;

public class Lab04_ReachableHost {
    public static void main(String[] args) {
        try {
            // Specify the host name
            String host = "www.facebook.com";

            // Get the IP address of the host
            InetAddress address = InetAddress.getByName(host);

            // Display host name
            System.out.println("Host Name: " + host);

            // Display IP address
            System.out.println("IP Address: " + address.getHostAddress());

            // Check whether the host is reachable
            // 5000 means 5000 milliseconds = 5 seconds
            boolean reachable = address.isReachable(5000);

            // Display the result
            if (reachable) {
                System.out.println("Host is reachable.");
            } else {
                System.out.println("Host is not reachable.");
            }

        } catch (Exception e) {
            // Display error message
            System.out.println("Error: " + e);
        }
    }
}
