package com.example.project.controller;


import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void notifyLogin(String email) {
        String loginMessage = email + " has logged in";
        messagingTemplate.convertAndSend("/topic/logins", loginMessage);
    }
}
