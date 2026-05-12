import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpServer {
    public static void main(String[] args) throws IOException {
        int port = 4321;

        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server listening on port" + port);

        while(true)
        {
            Socket clientSocket1 = serverSocket.accept();
            System.out.println("Client 1 connected");

            BufferedReader in1 = new BufferedReader(new InputStreamReader(clientSocket1.getInputStream()));

            PrintWriter out1 = new PrintWriter(clientSocket1.getOutputStream(), true);

            String message1;
            while((message1=in1.readLine())!=null)
            {
                System.out.println("Client 1 says: " + message1);
                out1.println("Server received: " + message1);
            }

            Socket clientSocket2 = serverSocket.accept();
            System.out.println("Client 2 connected");

            BufferedReader in2 = new BufferedReader(
                    new InputStreamReader(clientSocket1.getInputStream())
            );

            PrintWriter out2 = new PrintWriter(
                    clientSocket2.getOutputStream(), true
            );

            String message2;
            while ((message2 = in2.readLine()) != null) {
                System.out.println("Client 2 says: " + message2);
                out2.println("Server received: " + message2);
            }
            clientSocket1.close();
            clientSocket2.close();

        }
    }
}
