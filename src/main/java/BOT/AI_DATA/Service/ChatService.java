package BOT.AI_DATA.Service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private ChatClient chatClient;


    public ChatService(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }


    public String getanswer(String query) {
        while(query != null){
           return chatClient.prompt().user(query).call().content();
        }
        return new String("not valid input");
    }
}

