import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(8082);
        Socket socket = serverSocket.accept();
         while (true) {
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             String msg = reader.readLine();
             System.out.println(msg);
         }


    }
}
