package com.lansub.whatsapp_chatbot.repository;

import com.lansub.whatsapp_chatbot.model.ChatLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatLogRepository extends MongoRepository<ChatLog, String> {
    // Optional: you can add custom methods here like:
    // List<ChatLog> findBySenderNumber(String number);
}
