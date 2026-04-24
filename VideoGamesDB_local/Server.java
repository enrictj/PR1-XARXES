import java.net.ServerSocket;
import java.net.Socket;
import java.io.*;

public class Server {

    private static final int PORT = 2344;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor escoltant al port " + PORT);

            for (;;) {
                try (Socket socket = serverSocket.accept()) {
                    System.out.println("Client connectat: " + socket.getInetAddress());
                } catch (IOException ioe) {
                    System.err.println("Error acceptant connexió: " + ioe.getMessage());
                }
            }
        } catch (IOException ioe) {
            System.err.println("Error creant el ServerSocket: " + ioe.getMessage());
            System.exit(-1);
        }
    }
}