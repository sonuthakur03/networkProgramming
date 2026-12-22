// RMI: Find the greater of two numbers

package unit12_rmi.lab01_greater_number;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient {

    public static void main(String[] args) {

        try {
            // Get the registry from the RMI server
            Registry reg1 = LocateRegistry.getRegistry(2000);

            // Get the remote object
            rminterface obj2 = (rminterface) reg1.lookup("hi");

            // Call the remote method
            int result = obj2.greater(5, 7);

            System.out.println("Greater number is: " + result);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
