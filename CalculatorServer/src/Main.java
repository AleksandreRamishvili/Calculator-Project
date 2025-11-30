import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        try {
            InetSocketAddress addr = new InetSocketAddress("localhost", 6666);
            ServerSocket server = new ServerSocket();
            server.bind(addr);

            System.out.println("Waiting for connections...");

            ExecutorService pool = Executors.newFixedThreadPool(5);

            while (true) {
                Socket socket = server.accept();
                System.out.println("Client connected");
                pool.submit(new ClientHandler(socket));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
