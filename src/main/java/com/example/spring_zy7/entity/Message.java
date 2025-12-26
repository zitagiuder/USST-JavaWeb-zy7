package com.example.spring_zy7.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Message {
    private int id;
    private String title;
    private String content;
    private String sender;
    private String datetime;
    private int replyId;
}
