package Lab3;
import java.rmi.Naming;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            Calculator c = (Calculator) Naming.lookup("rmi://localhost/CalculatorService");
            System.out.println("Result of 10 + 5: " + c.add(10, 5));
            System.out.println("Result of 10 * 5: " + c.mul(10, 5));
        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}