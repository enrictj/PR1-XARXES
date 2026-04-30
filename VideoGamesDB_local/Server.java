import java.net.ServerSocket;
import java.net.Socket;
import java.io.*;

public class Server {

    private static final int PORT = 2344;
    private static final String DB_NAME = "VideoGamesDB_local/videogamesDB.dat";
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
            DataInputStream in   = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            int option = in.readInt();
            System.out.println("Opció rebuda: " + option);

            switch (option) {
                case 1:
                    listTitles(out);
                    break;
                case 2:
                    infoFromOneVideoGame(in, out);
                    break;
                case 3:
                    addVideoGame(in, out);
                    break;
                case 4:
                    deleteVideoGame(in, out);
                    break;
                default:
                    System.err.println("Opció desconeguda: " + option);
            }

        } catch (IOException ioe) {
            System.err.println("Error comunicant amb el client: " + ioe.getMessage());
        }
    }

    private static void listTitles(DataOutputStream out) throws IOException {
        int numVideoGames = videoGamesDB.getNumVideoGames();
        out.writeInt(numVideoGames);

        for (int i = 0; i < numVideoGames; i++) {
            VideoGameInfo vgi = videoGamesDB.readVideoGameInfo(i);
            out.writeUTF(vgi.getTitle());
        }
        out.flush();
        System.out.println("Llista de " + numVideoGames + " títols enviada.");
    }

    private static void infoFromOneVideoGame(DataInputStream in, DataOutputStream out)
            throws IOException {

        String searchText = in.readUTF();
        int index = videoGamesDB.searchVideoGame(searchText);

        if (index >= 0) {
            VideoGameInfo vgi = videoGamesDB.readVideoGameInfo(index);
            out.writeBoolean(true);
            byte[] data = vgi.toBytes();
            out.write(data);
        } else {
            out.writeBoolean(false);
        }
        out.flush();
        System.out.println("Cerca \"" + searchText + "\": " + (index >= 0 ? "trobat" : "no trobat"));
    }

    private static void addVideoGame(DataInputStream in, DataOutputStream out)
            throws IOException {

        byte[] data = new byte[VideoGameInfo.SIZE];
        in.readFully(data);

        VideoGameInfo vgi = VideoGameInfo.fromBytes(data);
        boolean success = videoGamesDB.insertVideoGame(vgi);

        out.writeBoolean(success);
        out.flush();
        System.out.println("Inserció de \"" + vgi.getTitle() + "\": " + (success ? "ok" : "ja existia"));
    }

    private static void deleteVideoGame(DataInputStream in, DataOutputStream out)
            throws IOException {

        String searchText = in.readUTF();
        boolean success = videoGamesDB.deleteVideoGame(searchText);

        out.writeBoolean(success);
        out.flush();
        System.out.println("Eliminació de \"" + searchText + "\": " + (success ? "ok" : "no trobat"));
    }
}