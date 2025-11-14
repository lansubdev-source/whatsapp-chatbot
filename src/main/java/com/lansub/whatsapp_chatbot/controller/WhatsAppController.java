package com.lansub.whatsapp_chatbot.controller;

import com.lansub.whatsapp_chatbot.model.ChatLog;
import com.lansub.whatsapp_chatbot.repository.ChatLogRepository;
import com.lansub.whatsapp_chatbot.service.OpenAiService;
import com.lansub.whatsapp_chatbot.service.TwilioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/whatsapp")
public class WhatsAppController {

    private final OpenAiService openAiService;
    private final TwilioService twilioService;
    private final ChatLogRepository chatLogRepository;

    public WhatsAppController(OpenAiService openAiService,
                              TwilioService twilioService,
                              ChatLogRepository chatLogRepository) {
        this.openAiService = openAiService;
        this.twilioService = twilioService;
        this.chatLogRepository = chatLogRepository;
    }
    @PostMapping("/incoming")
    public ResponseEntity<String> receiveMessage(@RequestParam Map<String, String> body) {
        System.out.println("Incoming message body: " + body);

        String from = body.get("From");
        String message = body.get("Body");

        if (from == null || message == null) {
            System.err.println("Missing 'From' or 'Body' in request");
            return ResponseEntity.badRequest().body("Missing parameters");
        }

        try {
            String reply = openAiService.getReply(message,from);
            twilioService.sendMessage(from, reply);

            ChatLog log = new ChatLog(null, from, message, reply, LocalDateTime.now());
            chatLogRepository.save(log);

            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/send-message")
    @CrossOrigin(origins = "http://localhost:3000") // frontend dev only
    public ResponseEntity<String> sendMessageFromFrontend(@RequestBody Map<String, String> body) {
        try {
            String from = "whatsapp:+14155238886";
            String message = body.get("message");

            if (message == null) {
                return ResponseEntity.badRequest().body("Missing message field");
            }

            String reply = openAiService.getReply(message,from);
            twilioService.sendMessage(from, reply);

            ChatLog log = new ChatLog(null, from, message, reply, LocalDateTime.now());
            chatLogRepository.save(log);

            return ResponseEntity.ok("Message sent from frontend");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Something went wrong: " + e.getMessage());
        }
    }
}
