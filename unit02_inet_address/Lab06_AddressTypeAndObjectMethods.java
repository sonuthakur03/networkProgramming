// Unit 2 - Lab 06 (Ch 2, Slides 22, 38-59): Address types (commented) & Object methods

package unit02_inet_address;

import java.net.*;

public class Lab06_AddressTypeAndObjectMethods {
    public static void main(String[] args) {
//        try {
//            // Create address object
//            InetAddress address = InetAddress.getByName("127.0.0.1");
//
//            System.out.println("IP Address: " + address.getHostAddress());
//
//            // Check loopback address
//            if (address.isLoopbackAddress()) {
//                System.out.println("It is a Loopback Address.");
//            }
//
//            // Check multicast address
//            if (address.isMulticastAddress()) {
//                System.out.println("It is a Multicast Address.");
//            }
//
//            // Check Link-local address
//            if (address.isLinkLocalAddress()) {
//                System.out.println("It is a Link-Local Address.");
//            }
//
//            // Check site-local address
//            if (address.isSiteLocalAddress()) {
//                System.out.println("It is a Site-Local Address.");
//            }
//
//        } catch (Exception e) {
//            System.out.println("Error: " + e);
//        }
            try {
                // Create two InetAddress objects
                InetAddress address1 = InetAddress.getByName("google.com");
                InetAddress address2 = InetAddress.getByName("instagram.com");

                // toString() method
                System.out.println("Address: " + address1.toString());
                System.out.println("Address: " + address2.toString());

                // equals() method
                if (address1.equals(address2)) {
                    System.out.println("Both addresses are same.");
                } else {
                    System.out.println("Both addresses are different.");
                }

                // hashCode() method
                System.out.println("Hash Code: " + address1.hashCode());
                System.out.println("Hash Code: " + address2.hashCode());

            } catch (Exception e) {
                System.out.println("Error: " + e);
            }
        }
    }
