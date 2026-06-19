package src;
import java.io.*;
import java.nio.file.*;
import java.util.*;



public class Chatbot {
    private static class Rule {
        final List<String> keywords;
        final String response;

        Rule(List<String> keywords, String response) {
            this.keywords = keywords;
            this.response = response;
        }
    }

    private final List<Rule> rules = new ArrayList<>();
    private final List<String> conversationLog = new ArrayList<>();
    private static final String FALLBACK_RESPONSE =
            "Sorry, I didn't quite understand that. Could you rephrase, or try asking about Java, OOP, or CodeAlpha?";

    public Chatbot(String knowledgeBasePath) {
        loadKnowledgeBase(knowledgeBasePath);
    }

    private void loadKnowledgeBase(String path) {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue; 
                }
                String[] parts = line.split("\\|", 2);
                if (parts.length != 2) {
                    continue; 
                }
                List<String> keywords = new ArrayList<>();
                for (String kw : parts[0].split(",")) {
                    keywords.add(kw.trim().toLowerCase());
                }
                String response = parts[1].trim();
                rules.add(new Rule(keywords, response));
            }
        } catch (IOException e) {
            System.err.println("Could not load knowledge base: " + e.getMessage());
        }
    }

    
    public String getResponse(String userInput) {
        if (userInput == null || userInput.trim().isEmpty()) {
            return "Please type something so I can help you!";
        }

        conversationLog.add("You: " + userInput);
        String normalized = normalize(userInput);

        Rule bestRule = null;
        int bestScore = 0;

        for (Rule rule : rules) {
            int score = 0;
            for (String keyword : rule.keywords) {
                if (normalized.contains(keyword)) {
                    score++;
                }
            }
            if (score > bestScore) {
                bestScore = score;
                bestRule = rule;
            }
        }

        String response = (bestRule != null) ? bestRule.response : FALLBACK_RESPONSE;
        conversationLog.add("Bot: " + response);
        return response;
    }

    private String normalize(String text) {
        return text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ").trim();
    }

    public void saveConversationLog(String filePath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(filePath))) {
            for (String entry : conversationLog) {
                writer.write(entry);
                writer.newLine();
            }
        }
    }

    public int getRuleCount() {
        return rules.size();
    }
}
