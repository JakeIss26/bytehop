import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 8082);
        OutputStream outputStream = socket.getOutputStream();
        PrintWriter writer = new PrintWriter(outputStream, true);
        Scanner scanner = new Scanner(System.in);
        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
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

            System.out.println("Server: " + msg);
        }
    }
}
