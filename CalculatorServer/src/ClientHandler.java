import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.time.LocalDateTime;

public class ClientHandler extends Thread {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            String currentPath = new java.io.File(".").getCanonicalPath();
            System.out.println(currentPath);
            File logFile = new File(currentPath, "log.txt");

            PrintWriter logWriter = new PrintWriter(new BufferedWriter(new FileWriter(logFile, true)));
            logWriter.println(LocalDateTime.now() + " - Connection from IP: " + socket.getInetAddress());
            logWriter.flush();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

            double lastRes = 0;
            String line;

            writer.println("Welcome To Calculator!\nCorrect format: number1 operator number2 (or use LASTRES)");
            while ((line = reader.readLine()) != null) {



                boolean useLast = false;

                if (line.startsWith("LASTRES")) {
                    useLast = true;
                    line = line.substring(7);
                }

                String regex = useLast
                        ? "([-+*/])(\\d+)"
                        : "(\\d+)([-+*/])(\\d+)";

                var matcher = java.util.regex.Pattern.compile(regex).matcher(line);

                if (!matcher.matches()) {
                    writer.println("Wrong input");
                    continue;
                }

                double a, b;
                String op;

                if (useLast) {
                    a = lastRes;
                    op = matcher.group(1);
                    b = Integer.parseInt(matcher.group(2));
                } else {
                    a = Integer.parseInt(matcher.group(1));
                    op = matcher.group(2);
                    b = Integer.parseInt(matcher.group(3));
                }

                double result = switch (op) {
                    case "+" -> a + b;
                    case "-" -> a - b;
                    case "*" -> a * b;
                    case "/" -> a / b;
                    default -> 0;
                };

                writer.println(result);
                lastRes = result;

                logWriter.println("Operation performed: " + line + "=" + result);
                logWriter.flush();
            }

            System.out.println("Client disconnected");
            socket.close();
            logWriter.close();

        } catch (IOException e) {
            System.out.println("Error with client: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
