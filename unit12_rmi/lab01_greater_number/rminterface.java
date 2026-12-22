// RMI: Find the greater of two numbers

package unit12_rmi.lab01_greater_number;

import java.rmi.Remote;
import java.rmi.RemoteException;

// Remote interface that extends java.rmi.Remote
public interface rminterface extends Remote {
    // Remote method to find the greater number
    int greater(int a, int b) throws RemoteException;
}
