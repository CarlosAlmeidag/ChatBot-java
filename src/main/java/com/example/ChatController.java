package com.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ChatController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Teste funcionando!";
    }

    @PostMapping("/")
    public String chat(@RequestParam("prompt") String prompt, Model model) {
        try {
            String response = OpenAi.getCompletion(prompt);
            model.addAttribute("response", response);
        } catch (Exception e) {
            model.addAttribute("response", "Erro: " + e.getMessage());
        }
        model.addAttribute("prompt", prompt);
        return "index";
    }
}