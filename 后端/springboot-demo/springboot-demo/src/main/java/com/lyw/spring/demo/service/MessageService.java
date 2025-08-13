package com.lyw.spring.demo.service;

import com.lyw.spring.demo.mapper.MessageMapper;
import com.lyw.spring.demo.model.MessageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageMapper messageMapper;
    public void addMessage(MessageInfo messageInfo) {
        messageMapper.insert(messageInfo);
    }

    public List<MessageInfo> queryAll() {
        return messageMapper.queryAll();
    }
}
