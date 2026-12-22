// Unit 2 - Lab 01 (Ch 2, Slide 13/34): Basic InetAddress (getLocalHost, getByName)

package unit02_inet_address;

import java.net.*;

public class Lab01_InetAddressDemo {
    public static void main(String[] args) {
        try {
            // Get local computer address
            InetAddress local = InetAddress.getLocalHost();

            // Display host name
            System.out.println("Host Name: " + local.getHostName());

            // Display IP address
            System.out.println("IP Address: " + local.getHostAddress());

            // Get address of a website
            InetAddress website = InetAddress.getByName("google.com");

            // Display website host name
            System.out.println("Website: " + website.getHostName());

            // Display website IP address
            System.out.println("Website IP: " + website.getHostAddress());

        } catch (Exception e) {
            // Display error message
            System.out.println(e);
        }
    }
}
