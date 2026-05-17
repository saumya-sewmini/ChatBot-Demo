# 🤖 Java OpenAI Chatbot with Conversation Memory

A lightweight, terminal-based conversational AI application built from scratch using **Java** and the **OpenAI Chat Completions API**. 

Unlike standard stateless API implementations, this project features a custom-built local memory management system using Java Collections to retain dialogue context, enabling seamless multi-turn conversations with the AI.

---

## 🚀 Features

* **Stateful Conversation Memory:** Dynamically tracks, updates, and passes previous user and assistant interactions back to the API to maintain full context.
* **System Prompt Customization:** Configured with an underlying system role to dictate the chatbot's baseline persona and behavior.
* **Robust Error Handling:** Built-in safeguards against API authentication issues, network request failures, and rate limits.
* **Clean Architecture:** Leverages dependency management through Maven for modern Java engineering practices.

---

## 🛠️ Tech Stack & Tools

* **Language:** Java (JDK 17+)
* **Build System:** Maven
* **IDE:** IntelliJ IDEA
* **API Wrapper:** `com.theokanning.openai-gpt3-java` (Retrofit / OkHttp under the hood)
* **LLM Model:** `gpt-3.5-turbo`

---

## 📦 Prerequisites & Configuration

Before running the application, ensure you have:
1. **Java Development Kit (JDK 17 or higher)** installed.
2. A valid **OpenAI API Key** with an active billing balance.

### Dependency Setup (`pom.xml`)
The project uses the following Maven dependency to communicate with the OpenAI endpoints:

```xml
<dependency>
    <groupId>com.theokanning.openai-gpt3-java</groupId>
    <artifactId>service</artifactId>
    <version>0.18.2</version>
</dependency>
