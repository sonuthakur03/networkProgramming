// RMI: Multiply two numbers

package unit12_rmi.lab02_multiply_numbers;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIMultiplyServer {
    public static void main(String[] args) {
        try {
            Implementationmultiply obj = new Implementationmultiply();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("MultiplyService", obj);
            System.out.println("Server is ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
