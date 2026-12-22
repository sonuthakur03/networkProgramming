// Unit 2 - Lab 02 (Ch 2, Slide 37): Host name and IP lookup from user input

package unit02_inet_address;

import java.net.*;
import java.util.*;

public class Lab02_HostInfo {
    public static void main(String[] args) {
        try {
            // Create Scanner object to take input
            Scanner sc = new Scanner(System.in);

            // Ask the user to enter a host name
            System.out.print("Enter host name: ");
            String host = sc.nextLine();

            // Get InetAddress object
            InetAddress address = InetAddress.getByName(host);

            // Display host name
            System.out.println("Host Name: " + address.getHostName());

            // Display IP address
            System.out.println("IP Address: " + address.getHostAddress());

            // Close Scanner
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
