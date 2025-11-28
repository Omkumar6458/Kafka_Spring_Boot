package com.example;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    private final KafkaProducerService producerService;

    public MessageController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    @GetMapping("/send/{msg}")
    public String sendMessage(@PathVariable String msg) {
        producerService.sendMessage(msg);
        return "Message sent: " + msg;
    }
}
