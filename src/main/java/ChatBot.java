import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.completion.chat.ChatMessageRole;
import com.theokanning.openai.service.OpenAiService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChatBot {

    public static void main(String[] args) {
        // 1. Initialize the OpenAI Service with your API key
        // Replace with your actual API key or use System.getenv("OPENAI_API_KEY")
        String apiKey = "YOUR_OPENAI_API_KEY_HERE";
        OpenAiService service = new OpenAiService(apiKey);

        // 2. Create a list to act as the chatbot's conversation memory
        List<ChatMessage> conversationHistory = new ArrayList<>();

        // Optional: Set a system prompt to define the chatbot's personality
        conversationHistory.add(new ChatMessage(ChatMessageRole.SYSTEM.value(), "You are a helpful, witty AI assistant."));

        Scanner scanner = new Scanner(System.in);
        System.out.println("🤖 Chatbot initialized! Type your message and press Enter (Type 'exit' to quit):");

        // 3. Start the chat loop
        while (true) {
            System.out.print("\nYou: ");
            String userInput = scanner.nextLine();

            // Check if the user wants to exit
            if (userInput.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            // Skip empty inputs
            if (userInput.trim().isEmpty()) {
                continue;
            }

            // 4. Add the user's message to the conversation memory
            conversationHistory.add(new ChatMessage(ChatMessageRole.USER.value(), userInput));

            try {
                System.out.print("AI is thinking...");

                // 5. Build the API request including the entire chat history
                ChatCompletionRequest completionRequest = ChatCompletionRequest.builder()
                        .messages(conversationHistory)
                        .model("gpt-3.5-turbo") // You can update this to "gpt-4o" if your account supports it
                        .stream(false)
                        .build();

                // 6. Send request to OpenAI and get the response
                List<ChatMessage> choices = service.createChatCompletion(completionRequest).getChoices().stream()
                        .map(choice -> choice.getMessage())
                        .toList();

                // Erase the "AI is thinking..." text line
                System.out.print("\r");

                if (!choices.isEmpty()) {
                    ChatMessage aiResponse = choices.get(0);

                    // Print the AI's response
                    System.out.println("AI: " + aiResponse.getContent());

                    // 7. Crucial Step: Add the AI's response to the memory so it remembers it next time
                    conversationHistory.add(aiResponse);
                }

            } catch (Exception e) {
                System.out.print("\r");
                System.out.println("❌ An error occurred: " + e.getMessage());
                System.out.println("Please check your API key, internet connection, or billing status.");
            }
        }

        scanner.close();
    }
}
