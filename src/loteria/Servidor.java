package loteria;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    public static final int PUERTO = 5000;
    public static final String ARCHIVO = "numero.txt";

    public static void main(String[] args) {

        try {
            ServerSocket servidor = new ServerSocket(PUERTO);
            System.out.println("Servidor iniciado en puerto " + PUERTO);

            while (true) {
                Socket cliente = servidor.accept();
                System.out.println("Cliente conectado");

                ManejadorCliente manejador = new ManejadorCliente(cliente, ARCHIVO);
                Thread hilo = new Thread(manejador);
                hilo.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
