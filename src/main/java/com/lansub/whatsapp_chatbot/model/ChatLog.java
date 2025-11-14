package com.lansub.whatsapp_chatbot.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "chat_logs")
public class ChatLog {

    @Id
    private String id;

    private String senderNumber;
    private String userMessage;
    private String botReply;
    private LocalDateTime timestamp;

    // ✅ Default constructor
    public ChatLog() {}

    // ✅ All-args constructor
    public ChatLog(String id, String senderNumber, String userMessage, String botReply, LocalDateTime timestamp) {
        this.id = id;
        this.senderNumber = senderNumber;
        this.userMessage = userMessage;
        this.botReply = botReply;
        this.timestamp = timestamp;
    }

    // ✅ Getters and setters (generate using IDE or write manually)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSenderNumber() { return senderNumber; }
    public void setSenderNumber(String senderNumber) { this.senderNumber = senderNumber; }

    public String getUserMessage() { return userMessage; }
    public void setUserMessage(String userMessage) { this.userMessage = userMessage; }

    public String getBotReply() { return botReply; }
    public void setBotReply(String botReply) { this.botReply = botReply; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
