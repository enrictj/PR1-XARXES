import java.net.ServerSocket;
import java.net.Socket;
import java.io.*;

public class Server {

    private static final int PORT = 2344;
    private static final String DB_NAME = "videogamesDB.dat";
    private static VideoGamesDB videoGamesDB;

    public static void main(String[] args) {
        try {
            videoGamesDB = new VideoGamesDB(DB_NAME);
        } catch (IOException ioe) {
            System.err.println("Error obrint la base de dades!");
            System.exit(-1);
        }

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor escoltant al port " + PORT);

            for (;;) {
                try (Socket socket = serverSocket.accept()) {
                    System.out.println("Client connectat: " + socket.getInetAddress());
                    handleClient(socket);
                } catch (IOException ioe) {
                    System.err.println("Error acceptant connexió: " + ioe.getMessage());
                }
            }
        } catch (IOException ioe) {
            System.err.println("Error creant el ServerSocket: " + ioe.getMessage());
            System.exit(-1);
        }
    }

    private static void handleClient(Socket socket) {
        try {
            DataInputStream in  = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            int option = in.readInt();
            System.out.println("Opció rebuda: " + option);

        } catch (IOException ioe) {
            System.err.println("Error comunicant amb el client: " + ioe.getMessage());
        }
    }
}