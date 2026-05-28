package Lab4;
import java.net.*;
import java.util.*;

public class RPCServer {
    public RPCServer() {
        try {
            DatagramSocket ds = new DatagramSocket(1200); // Port for requests
            byte[] b = new byte[4096];
            System.out.println("RPC Server is running on port 1200...");

            while (true) {
                DatagramPacket dp = new DatagramPacket(b, b.length);
                ds.receive(dp); // Receive command from client [cite: 341]
                
                String str = new String(dp.getData(), 0, dp.getLength());
                if (str.equalsIgnoreCase("q")) break;

                StringTokenizer st = new StringTokenizer(str, " ");
                String method = st.nextToken();
                int v1 = Integer.parseInt(st.nextToken());
                int v2 = Integer.parseInt(st.nextToken());

                String result = calculate(method, v1, v2);

                // Send result back to client on port 1300 [cite: 362-366]
                byte[] b1 = result.getBytes();
                DatagramSocket dsOut = new DatagramSocket();
                DatagramPacket dpOut = new DatagramPacket(b1, b1.length, InetAddress.getLocalHost(), 1300);
                dsOut.send(dpOut);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private String calculate(String method, int v1, int v2) {
        if (method.equalsIgnoreCase("add")) return "" + (v1 + v2);
        if (method.equalsIgnoreCase("sub")) return "" + (v1 - v2);
        if (method.equalsIgnoreCase("mul")) return "" + (v1 * v2);
        if (method.equalsIgnoreCase("div")) return v2 != 0 ? "" + (v1 / v2) : "Error: Div by 0";
        if (method.equalsIgnoreCase("gcd")) return "" + findGCD(v1, v2);
        if (method.equalsIgnoreCase("lcm")) return "" + ((v1 * v2) / findGCD(v1, v2));
        return "Unknown Method";
    }

    private int findGCD(int a, int b) {
        return b == 0 ? a : findGCD(b, a % b);
    }

    public static void main(String[] args) { new RPCServer(); }
}