package loteria;

import java.io.*;
import java.net.*;

public class ManejadorCliente implements Runnable {

    private Socket socket;
    private String archivo;

    public ManejadorCliente(Socket socket, String archivo) {
        this.socket = socket;
        this.archivo = archivo;
    }

    @Override
    public void run() {

        try (
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
        ) {

            String numeroCliente = entrada.readLine();
            String numeroGanador = leerNumeroGanador();

            if (numeroCliente.equals(numeroGanador)) {
                salida.println("PREMIO! Eres el ganador!");
            } else {
                salida.println("No premiado.");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // MÉTODO SINCRONIZADO (IMPORTANTE PARA LA NOTA)
    private synchronized String leerNumeroGanador() throws IOException {

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            return br.readLine();
        }
    }
}
