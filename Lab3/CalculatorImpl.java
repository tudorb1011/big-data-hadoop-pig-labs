package Lab3;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorImpl extends UnicastRemoteObject implements Calculator {
    protected CalculatorImpl() throws RemoteException {
        super();
    }

    public long add(long a, long b) { return a + b; }
    public long sub(long a, long b) { return a - b; }
    public long mul(long a, long b) { return a * b; }
    public long div(long a, long b) { 
        if (b == 0) throw new ArithmeticException("Divide by zero");
        return a / b; 
    }
}