package Interface;

import javax.swing.JFrame;
import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class ServeurUI extends JFrame {
    private JTextArea textArea;
    private static final int PORT = 12345;

    public ServeurUI() {
        setTitle("Serveur");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        new Thread(this::startServer).start(); // Démarrer le serveur dans un thread
    }

    private void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            log("Serveur en attente de connexions sur le port " + PORT + "...");

            while (true) {
                Socket socket = serverSocket.accept();
                log("Client connecté : " + socket.getInetAddress());

                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                String message;
                while ((message = reader.readLine()) != null) {
                    log("Message reçu : " + message);
                }

                socket.close();
            }
        } catch (Exception e) {
            log("Erreur : " + e.getMessage());
        }
    }

    private void log(String message) {
        SwingUtilities.invokeLater(() -> textArea.append(message + "\n"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ServeurUI().setVisible(true));  // Corrigé ici
    }
}
