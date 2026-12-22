// RMI: Find the greater of two numbers

package unit12_rmi.lab01_greater_number;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {

    public static void main(String[] args) {

        try {
            Registry reg = LocateRegistry.createRegistry(2000);

            InterfaceImplementation obj = new InterfaceImplementation();

            reg.rebind("hi", obj);

            System.out.println("Server is ready...");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
