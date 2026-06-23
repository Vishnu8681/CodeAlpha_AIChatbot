# CodeAlpha_AIChatbot

A Java-based rule-driven AI chatbot built for the **CodeAlpha Java Programming Internship — Task 3**.

## Features
- **Rule-based NLP matching**: normalizes input (lowercasing, punctuation stripping) and matches it against a keyword-driven knowledge base.
- **External knowledge base**: FAQ rules are stored in `data/knowledge_base.txt` and loaded via file I/O — easy to extend without touching code.
- **GUI interface**: built with Java Swing — chat window, input field, Send button, and Enter-key support.
- **Save chat log**: exports the full conversation to a `.txt` file via a file chooser dialog.
- **Fallback handling**: gracefully responds when no rule matches.

## Project Structure
```
CodeAlpha_AIChatbot/
├── src/
│   ├── Chatbot.java       # Core chatbot logic (matching, scoring, file I/O)
│   └── ChatbotGUI.java    # Swing GUI front-end
├── data/
│   └── knowledge_base.txt # FAQ rules (keyword1,keyword2|response)
└── README.md
```

## How It Works
1. `Chatbot` loads `data/knowledge_base.txt` on startup. Each line is `keywords|response`.
2. When the user sends a message, the bot normalizes the text and scores every rule by how many of its keywords appear in the input.
3. The rule with the highest score wins; ties default to the first match; no match triggers a fallback response.
4. Every exchange is logged in memory and can be saved to disk anytime.

## How to Run
Requires JDK 11+.

```bash
# From the project root
javac -d bin src/Chatbot.java src/ChatbotGUI.java
java -cp bin ChatbotGUI
```

Make sure you run the `java` command **from the project root** so the relative path `data/knowledge_base.txt` resolves correctly. (If you run from elsewhere, edit the path passed to `new Chatbot(...)` in `ChatbotGUI.java`.)

## Extending the Knowledge Base
Add new lines to `data/knowledge_base.txt` in this format:
```
keyword1,keyword2,keyword3|Your response text here
```
No recompilation needed — just restart the app.

## Sample Interaction
```
You: What is Java?
Bot: Java is a high-level, object-oriented programming language known for its portability via the JVM (Java Virtual Machine).

You: tell me a joke
Bot: Why do programmers prefer dark mode? Because light attracts bugs!
```

## Built For
CodeAlpha Java Programming Internship — Task 3: Artificial Intelligence Chatbot.

## Author
M.Vishnu Varthan - https://github.com/Vishnu8681/CodeAlpha_AIChatbot
