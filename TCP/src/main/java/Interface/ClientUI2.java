package Interface;

import java.awt.BorderLayout;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class ClientUI2 extends JFrame {
    private JTextField textField;
    private static final String SERVER_IP = "127.0.0.1"; // Adresse du serveur (localhost)
    private static final int PORT = 12345;

    public ClientUI2() {
        setTitle("Client");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Zone de texte pour taper le message
        textField = new JTextField();
        JButton sendButton = new JButton("Envoyer");
        JButton cancelButton = new JButton("Annuler");

        // Actions des boutons
        sendButton.addActionListener(e -> sendMessage());
        cancelButton.addActionListener(e -> textField.setText(""));

        // Disposition des composants
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Message :"), BorderLayout.WEST);
        panel.add(textField, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(sendButton);
        buttonPanel.add(cancelButton);

        add(panel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void sendMessage() {
        String message = textField.getText();
        if (message.isEmpty()) return;

        try (Socket socket = new Socket(SERVER_IP, PORT);
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {
            writer.println(message);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur d'envoi : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClientUI2().setVisible(true));  // Corrigé ici
    }
}
