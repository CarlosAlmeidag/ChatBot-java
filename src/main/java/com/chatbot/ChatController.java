package com.chatbot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    @Autowired
    private OpenAi openAiService;


    @GetMapping("/chat")
    public String conversar(@RequestParam String mensagem) {
        try {

            return openAiService.getCompletion(mensagem);
        } catch (Exception e) {
            return "Ops, deu erro: " + e.getMessage();
        }
    }
}