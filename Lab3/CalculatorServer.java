package Lab3;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Start the registry programmatically on port 1099
            LocateRegistry.createRegistry(1099); 
            
            Calculator engine = new CalculatorImpl();
            Naming.rebind("rmi://localhost/CalculatorService", engine);
            System.out.println("Calculator Server is running...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}