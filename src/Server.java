import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(8082);
        Socket socket = serverSocket.accept();
        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
        Scanner scanner = new Scanner(System.in);
        Thread inputThread = new Thread(() -> {
            while (true) {
                writer.println(scanner.nextLine());
            }
        });

        inputThread.setDaemon(true);

        inputThread.start();
         while (true) {
             String msg = reader.readLine();
             if (msg == null) {
                 socket.close();
                 break;
             }
             System.out.println("Client: " + msg);
         }
    }
}
