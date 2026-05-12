import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TcpClient1 {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 4321);

        BufferedReader serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        PrintWriter serverOut = new PrintWriter(socket.getOutputStream(),true);

        BufferedReader userinput = new BufferedReader(new InputStreamReader(System.in));

        String userMessage;

        while (true) {
            System.out.print("You: ");
            userMessage = userinput.readLine();

            if (userMessage.equalsIgnoreCase("exit")) {
                break;
            }

            serverOut.println(userMessage);

            String response = serverIn.readLine();
            System.out.println("Server: " + response);
        }

        socket.close();
    }
}
