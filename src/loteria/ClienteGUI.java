package loteria;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class ClienteGUI extends JFrame {

    private JTextField campoNumero;
    private JTextArea areaResultado;

    public ClienteGUI() {

        setTitle("Cliente Lotería");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel etiqueta = new JLabel("Introduce número de 5 cifras:");
        etiqueta.setAlignmentX(Component.CENTER_ALIGNMENT);

        campoNumero = new JTextField();
        campoNumero.setMaximumSize(new Dimension(200, 30));

        JButton botonEnviar = new JButton("Comprobar");
        botonEnviar.setAlignmentX(Component.CENTER_ALIGNMENT);

        areaResultado = new JTextArea(2, 20);
        areaResultado.setEditable(false);

        panel.add(Box.createVerticalStrut(15));
        panel.add(etiqueta);
        panel.add(Box.createVerticalStrut(10));
        panel.add(campoNumero);
        panel.add(Box.createVerticalStrut(10));
        panel.add(botonEnviar);
        panel.add(Box.createVerticalStrut(10));
        panel.add(areaResultado);

        add(panel);

        botonEnviar.addActionListener(e -> enviarNumero());
    }

    private void enviarNumero() {

        try (
            Socket socket = new Socket("localhost", 5000);
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        ) {

            String numero = campoNumero.getText();
            salida.println(numero);

            String respuesta = entrada.readLine();
            areaResultado.setText(respuesta);

        } catch (IOException e) {
            areaResultado.setText("Error de conexión");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClienteGUI().setVisible(true));
    }
}
