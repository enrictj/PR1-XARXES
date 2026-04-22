import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    private static final String VIDEOGAMES_DB_NAME = "videogamesDB.dat";
    private static VideoGamesDB videoGamesDB;

    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcio = 0;

        while (opcio != 5) {
            System.out.println ("Menú d'opcions:");
            System.out.println ("1 - Llista els títols dels videojocs.");
            System.out.println ("2 - Mostra la informació d'un videojoc.");
            System.out.println ("3 - Afegeix un videojoc.");
            System.out.println ("4 - Elimina un videojoc.");
            System.out.println ("5 - Sortir.");
            System.out.println ("Escull una opció");
            opcio = scanner.nextInt();

            switch (opcio) {
                case 1:
                    try {
                        Socket socket = new Socket("127.0.0.1", 2344);
                        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                        DataInputStream in = new DataInputStream(socket.getInputStream());

                        out.writeInt(1);
                        int num = in.readInt();
                        for (int i = 0; i < num; i++) {
                            System.out.println(in.readUTF());
                        }
                        socket.close();
                    } catch (IOException e) {
                        System.out.println("Impossible connectar amb el servidor.");
                    }
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    System.out.println("Sortint.");
                    break;
                default:
                    System.out.println("Opció no vàlida");
            }
        }

    }


    }







