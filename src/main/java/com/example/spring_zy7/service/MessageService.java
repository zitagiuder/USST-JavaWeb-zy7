package com.example.spring_zy7.service;

import com.example.spring_zy7.entity.Message;
import org.springframework.stereotype.Service;
import org.springframework.web.util.HtmlUtils;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageService {
    private final List<Message> messages = new ArrayList<>();
    private int currentId = 0;

    public MessageService() {
        messages.add(new Message(1, "Welcome to the forum!", "This is the first message.", "admin", "2023-01-01 10:00:00", 0));
        messages.add(new Message(2, "How to use this forum?", "I have a question about...", "user1", "2023-01-02 11:00:00", 0));
        messages.add(new Message(3, "Re: Welcome to the forum!", "Thank you!", "user2", "2023-01-03 12:00:00", 1));
        currentId = messages.size();
    }

    public List<Message> getThreads(int replyId) {
        return messages.stream()
                .filter(m -> m.getReplyId() == replyId)
                .collect(Collectors.toList());
    }

    public Message getMessageById(int id) {
        return messages.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addMessage(String title, String content, String username, int replyId) {
        synchronized (messages) {
            String safeTitle = HtmlUtils.htmlEscape(title);
            String safeContent = HtmlUtils.htmlEscape(content);

            Message message = new Message();
            message.setId(++currentId);
            message.setTitle(safeTitle);
            message.setContent(safeContent);
            message.setSender(username);
            message.setReplyId(replyId);
            message.setDatetime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            messages.add(message);
        }
    }
}
