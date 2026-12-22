// RMI: Multiply two numbers

package unit12_rmi.lab02_multiply_numbers;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIMultiplyClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            rmmultiply stub = (rmmultiply) registry.lookup("MultiplyService");
            System.out.println("Product: " + stub.multiply(25, 40));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
