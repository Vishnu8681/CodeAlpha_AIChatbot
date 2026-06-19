package src;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;


public class ChatbotGUI extends JFrame {

    private final Chatbot chatbot;
    private final JTextArea chatArea;
    private final JTextField inputField;

    public ChatbotGUI() {
        super("CodeAlpha AI Chatbot");

        chatbot = new Chatbot("data/knowledge_base.txt");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JTextField titleBox = new JTextField("CodeAlpha AI Chatbot");
        titleBox.setEditable(false);
        titleBox.setHorizontalAlignment(JTextField.CENTER);
        titleBox.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleBox.setBackground(new Color(40, 44, 52));
        titleBox.setForeground(Color.WHITE);
        titleBox.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titleBox, BorderLayout.NORTH);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        chatArea.setMargin(new Insets(8, 8, 8, 8));
        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        inputField = new JTextField();
        inputField.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JButton sendButton = new JButton("Send");
        JButton saveButton = new JButton("Save Chat");

        JPanel bottomPanel = new JPanel(new BorderLayout(6, 6));
        bottomPanel.add(inputField, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 6, 0));
        buttonPanel.add(sendButton);
        buttonPanel.add(saveButton);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        appendToChat("Bot: Hi! I'm your CodeAlpha AI Chatbot. Ask me something (try 'help').");

        sendButton.addActionListener(this::handleSend);
        inputField.addActionListener(this::handleSend); 
        saveButton.addActionListener(this::handleSave);
    }

    private void handleSend(ActionEvent e) {
        String userText = inputField.getText().trim();
        if (userText.isEmpty()) {
            return;
        }
        appendToChat("You: " + userText);
        String reply = chatbot.getResponse(userText);
        appendToChat("Bot: " + reply);
        inputField.setText("");
    }

    private void handleSave(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File("chat_log.txt"));
        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                chatbot.saveConversationLog(chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Chat saved successfully!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Failed to save chat: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void appendToChat(String line) {
        chatArea.append(line + "\n\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChatbotGUI().setVisible(true));
    }
}