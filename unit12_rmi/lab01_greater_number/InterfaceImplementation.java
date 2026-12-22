// RMI: Find the greater of two numbers

package unit12_rmi.lab01_greater_number;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

// Implementation of the remote interface
public class InterfaceImplementation extends UnicastRemoteObject implements rminterface {

    public InterfaceImplementation() throws RemoteException {
        super();
    }

    // Returns the greater of the two numbers
    @Override
    public int greater(int a, int b) throws RemoteException {
        return (a > b) ? a : b;
    }
}
