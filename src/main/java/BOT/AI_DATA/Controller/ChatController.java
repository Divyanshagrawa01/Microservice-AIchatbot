package BOT.AI_DATA.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import BOT.AI_DATA.Service.ChatService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/Question")
public class ChatController {

    private ChatService chatService;

    public ChatController(ChatService chatService){
      this.chatService=chatService;
    }

    @GetMapping("/ask")
    public ResponseEntity<String> getanswer(@RequestParam String query){
        return ResponseEntity.ok(chatService.getanswer(query));
    }
    
}
