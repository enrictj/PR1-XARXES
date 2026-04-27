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
                    try{
                        System.out.println("Introdueix el títol o part del títol:");
                        String cerca = scanner.nextLine();

                        Socket socket = new Socket("127.0.0.1", 2344);
                        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                        DataInputStream in = new DataInputStream(socket.getInputStream());

                        out.writeInt(2);
                        out.writeUTF(cerca);

                        boolean trobat = in.readBoolean();
                        if (trobat) {
                            byte [] bytes = new byte[VideoGameInfo.SIZE];
                            in.readFully(bytes);
                            VideoGameInfo vg = VideoGameInfo.fromBytes(bytes);
                            System.out.println(vg);
                        }
                        else{
                            System.out.println("Videojoc no trobat.");
                        }
                        socket.close();
                    }catch (IOException e) {
                        System.out.println("Impossible connectar amb el servidor.");
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Títol: ");
                        String titol = scanner.nextLine();
                        System.out.print("Sèrie: ");
                        String serie = scanner.nextLine();
                        System.out.print ("Editor: ");
                        String publisher = scanner.nextLine();
                        System.out.print("Any: ");
                        short any = scanner.nextShort();
                        System.out.print("Vendes: ");
                        int vendes = scanner.nextInt();
                        scanner.nextLine();

                        VideoGameInfo vg = new VideoGameInfo(titol, serie, publisher, any, vendes);

                        Socket socket = new Socket("127.0.0.1", 2344);
                        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                        DataInputStream in = new DataInputStream(socket.getInputStream());

                        out.writeInt(3);
                        out.write(vg.toBytes());

                        boolean inserit = in.readBoolean();
                        if (!inserit) {
                            System.out.println("Videojoc ja a la base de dades.");
                        }
                        socket.close();
                    }catch (IOException e){
                        System.out.println("Impossible connectar amb el servidor.");
                    }
                    break;
                case 4:
                    try {
                        System.out.println("Introdueix el títol o part del títol:");
                        String cerca = scanner.nextLine();

                        Socket socket = new Socket("127.0.0.1", 2344);
                        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                        DataInputStream in = new DataInputStream(socket.getInputStream());

                        out.writeInt(4);
                        out.writeUTF(cerca);

                        boolean eliminat = in.readBoolean();
                        if (!eliminat) {
                            System.out.println("Videojoc no trobat.");
                        }
                        socket.close();
                    }
                    catch (IOException e) {
                        System.out.println("Impossible connectar amb el servidor.");
                    }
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







