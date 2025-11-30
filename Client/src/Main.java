import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try {
            System.out.println("Trying to connect to server");
            InetSocketAddress addr = new InetSocketAddress("localhost", 6666);
            Socket socket = new Socket();
            socket.connect(addr);
            System.out.println("Connected to Sevrer.");

            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            String text;
            String echo;
            echo = reader.readLine();
            System.out.println(echo);
            echo = reader.readLine();
            System.out.println(echo);

            Scanner sc = new Scanner(System.in);

            while (true){
                text = sc.nextLine();
                writer.println(text);
                if (text.equals("goodbye")){
                    break;
                }
                echo = reader.readLine();
                System.out.println(echo);
            }

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}