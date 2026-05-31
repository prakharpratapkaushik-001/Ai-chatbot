import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import javax.swing.*;

public class AIChatbotGUI extends JFrame implements ActionListener {

    // GUI Components
    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    // Knowledge Base (Rule-Based AI)
    HashMap<String, String> knowledgeBase;

    // Constructor
    AIChatbotGUI() {

        // Frame Settings
        setTitle("AI Chatbot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Chat Area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input Panel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        inputField = new JTextField();
        sendButton = new JButton("Send");

        sendButton.addActionListener(this);

        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        // Add Components
        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        // Initialize chatbot knowledge
        initializeKnowledgeBase();

        // Welcome Message
        chatArea.append("Bot: Hello! I am your AI Chatbot.\n");
        chatArea.append("Bot: Ask me anything.\n\n");

        setVisible(true);
    }

    // Training the Bot with FAQs
    public void initializeKnowledgeBase() {

        knowledgeBase = new HashMap<>();

        knowledgeBase.put("hello", "Hello! How can I help you?");
        knowledgeBase.put("hi", "Hi there!");
        knowledgeBase.put("how are you", "I am fine. Thanks for asking.");
        knowledgeBase.put("what is java",
                "Java is a high-level object-oriented programming language.");

        knowledgeBase.put("what is ai",
                "Artificial Intelligence enables machines to think and learn.");

        knowledgeBase.put("what is machine learning",
                "Machine Learning is a branch of AI that learns from data.");

        knowledgeBase.put("bye", "Goodbye! Have a nice day.");

        knowledgeBase.put("who created java",
                "Java was developed by James Gosling at Sun Microsystems.");
    }

    // Action when Send button is clicked
    @Override
    public void actionPerformed(ActionEvent e) {

        String userInput = inputField.getText().toLowerCase().trim();

        if (userInput.isEmpty()) {
            return;
        }

        // Display User Message
        chatArea.append("You: " + userInput + "\n");

        // Generate Bot Response
        String response = getBotResponse(userInput);

        // Display Bot Response
        chatArea.append("Bot: " + response + "\n\n");

        // Clear Input Field
        inputField.setText("");
    }

    // Natural Language Processing Logic
    public String getBotResponse(String input) {

        // Exact Match
        if (knowledgeBase.containsKey(input)) {
            return knowledgeBase.get(input);
        }

        // Keyword Matching (Simple NLP)
        if (input.contains("java")) {
            return "Java is widely used for web, desktop, and mobile applications.";
        }

        if (input.contains("ai")) {
            return "AI is transforming the future of technology.";
        }

        if (input.contains("machine learning")) {
            return "Machine Learning allows systems to improve automatically.";
        }

        if (input.contains("name")) {
            return "I am an AI Chatbot created in Java.";
        }

        // Default Response
        return "Sorry, I do not understand that. Please ask another question.";
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new AIChatbotGUI();
        });
    }
}
