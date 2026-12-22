// RMI: Multiply two numbers

package unit12_rmi.lab02_multiply_numbers;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Implementationmultiply extends UnicastRemoteObject implements rmmultiply {
    public Implementationmultiply() throws RemoteException {
        super();
    }

    @Override
    public int multiply(int a, int b) throws RemoteException {
        return a * b;
    }
}
