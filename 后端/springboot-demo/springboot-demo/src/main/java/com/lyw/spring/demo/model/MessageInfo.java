package com.lyw.spring.demo.model;

import lombok.Data;

@Data
public class MessageInfo {

    private Integer id;
    private String from;
    private String to;
    private String message;
    private Integer deleteFlag;
    private String createTime;
    private String updateTime;

}
