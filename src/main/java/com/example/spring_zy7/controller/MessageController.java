package com.example.spring_zy7.controller;

import com.example.spring_zy7.annotation.LoginRequired;
import com.example.spring_zy7.entity.Message;
import com.example.spring_zy7.entity.User;
import com.example.spring_zy7.service.MessageService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MessageController {
    @Autowired
    private MessageService messageService;

    @GetMapping("/messages")
    public String messageList(Model model) {
        List<Message> threads = messageService.getThreads(0);
        model.addAttribute("threads", threads);
        return "messages";
    }

    @GetMapping("/messages/{id}")
    public String messageDetail(@PathVariable("id") int id, Model model) {
        Message topic = messageService.getMessageById(id);
        if (topic == null) {
            return "redirect:/messages";
        }
        List<Message> replies = messageService.getThreads(id);
        model.addAttribute("topic", topic);
        model.addAttribute("replies", replies);
        return "message";
    }

    @LoginRequired
    @PostMapping("/messages")
    public String postMessage(@RequestParam("title") String title,
                              @RequestParam("content") String content,
                              @RequestParam("replyId") int replyId,
                              HttpSession session) {
        User user = (User) session.getAttribute("user");
        messageService.addMessage(title, content, user.getUsername(), replyId);
        if (replyId == 0) {
            return "redirect:/messages";
        } else {
            return "redirect:/messages/" + replyId;
        }
    }
}
