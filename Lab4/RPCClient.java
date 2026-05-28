package Lab4;
import java.io.*;
import java.net.*;

public class RPCClient {
    public RPCClient() {
        try {
            DatagramSocket ds = new DatagramSocket(); // Sending socket
            DatagramSocket dsIn = new DatagramSocket(1300); // Receiving socket [cite: 299]
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("RPC Client Started. Enter: method val1 val2 (e.g., add 10 5)");
            
            while (true) {
                System.out.print("> ");
                String str = br.readLine();
                byte[] b = str.getBytes();
                
                // Send request to server on port 1200 [cite: 308]
                ds.send(new DatagramPacket(b, b.length, InetAddress.getLocalHost(), 1200));

                if (str.equalsIgnoreCase("q")) break;

                // Wait for result from server [cite: 311]
                byte[] bIn = new byte[4096];
                DatagramPacket dpIn = new DatagramPacket(bIn, bIn.length);
                dsIn.receive(dpIn);
                
                String result = new String(dpIn.getData(), 0, dpIn.getLength());
                System.out.println("Server Result: " + result);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void main(String[] args) { new RPCClient(); }
}