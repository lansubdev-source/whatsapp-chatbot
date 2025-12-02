# 💬 WhatsApp AI Chatbot – Twilio + OpenAI + Spring Boot + MongoDB
## 💬 WhatsApp AI Chatbot — Twilio + OpenAI + Spring Boot + MongoDB

A production-ready WhatsApp AI chatbot that integrates Twilio WhatsApp API, OpenAI GPT, a Spring Boot backend, and MongoDB to deliver real-time AI responses and persistent conversations.

---

## Key Capabilities

- AI-generated replies using OpenAI GPT
- WhatsApp messaging via Twilio (Sandbox / Live)
- Per-user session context and conversation history
- Persistent storage in MongoDB
- RESTful Spring Boot backend with Twilio webhook support
- Easy local testing via ngrok

---

## Features

### AI Chat Responses
- Intelligent replies via OpenAI GPT
- Context maintenance for follow-ups
- Customizable AI behavior in service layer

### WhatsApp Integration
- Twilio Sandbox / Live WhatsApp API
- Instant auto-replies and multi-user support
- Webhook-driven message handling

### Conversation Management
- Chats stored in MongoDB documents
- Users mapped by WhatsApp number
- Message history tracking and retrieval

### Developer Experience
- Clear environment configuration
- Local run with Maven
- ngrok for public webhook testing
- Postman examples for API testing

---

## Architecture

User WhatsApp → Twilio Webhook → Spring Boot Backend → (OpenAI GPT API, MongoDB)

Flow:
- Twilio receives messages and forwards to backend webhook
- Backend processes input, queries OpenAI, stores messages, returns reply
- Twilio sends response back to WhatsApp

---

## Tech Stack

- Java 17, Spring Boot, Spring Web
- Twilio Java SDK
- OpenAI API
- MongoDB (Cloud or local) + Spring Data
- Lombok, Maven
- ngrok, Postman, Twilio Console

---

## Environment (application.properties)

Create `src/main/resources/application.properties` with the following keys:

```properties
twilio.account.sid=your_twilio_sid
twilio.auth.token=your_twilio_auth_token
twilio.whatsapp.number=whatsapp:+your_twilio_number

openai.api.key=your_openai_key

spring.data.mongodb.uri=mongodb+srv://<user>:<pass>@cluster0.mongodb.net/dbname?retryWrites=true&w=majority
```

---

## Getting Started (Local)

1. Clone the repository
```bash
git clone https://github.com/your-repo/whatsapp-chatbot.git
cd whatsapp-chatbot
```

2. Configure environment
- Edit `src/main/resources/application.properties` and add Twilio, OpenAI, and MongoDB values.

3. Run the backend
```bash
mvn spring-boot:run
# Backend runs at http://localhost:8080
```

4. Expose locally with ngrok
```bash
ngrok http 8080
# Copy the HTTPS forwarding URL
```

5. Configure Twilio webhook
- Twilio Console → Messaging → Sandbox / WhatsApp (or phone number) → Webhook URL:
    - URL: `https://<your-ngrok-url>/whatsapp/webhook`
    - Method: `POST`

6. Test from WhatsApp
- Join the Twilio sandbox (if using sandbox): `join <sandbox-code>`
- Send a message to your Twilio WhatsApp number; the bot should reply.

---

## API Testing (Postman example)

POST `http://localhost:8080/whatsapp/webhook`  
Body (form-encoded or JSON depending on your controller):
```
To=whatsapp:+123...
From=whatsapp:+456...
Body=hi
```

---

## Future Enhancements (Ideas)

- Multi-agent routing
- Image and voice message support
- Admin dashboard and analytics
- Template messages and subscription flows
- Automated workflows and triggers

---

## Developer Notes

- Modify AI behavior in the ChatService implementation.
- Ensure Twilio webhook endpoint is publicly accessible (ngrok or hosted).
- MongoDB stores conversation documents; keep schema migrations in mind.

---

## Author

Developed by Jeffrin M. — WhatsApp Chatbot Project (AI & IoT Team)
