// RMI: Multiply two numbers

package unit12_rmi.lab02_multiply_numbers;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface rmmultiply extends Remote {
    int multiply(int a, int b) throws RemoteException;
}
