package com.lyw.spring.demo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lyw.spring.demo.model.UserInfo;
import org.junit.jupiter.api.Test;

public class JsonTest {

    // 对象转json,使用jackson,提供的类ObjectMapper,不需要手动导入SpringBoot已经自动集成
    @Test
    void testObjectToJson() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        //创建java对象
        UserInfo userInfo =  new UserInfo("张三", 18, "男");
//        userInfo.setName("张三");
//        userInfo.setAge(18);
//        userInfo.setGender("男");
        String s = objectMapper.writeValueAsString(userInfo);
        System.out.println(s);
    }

    // json转对象
    @Test
    void testJsonToObject() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        //定义一个json字符串
        String json = "{\"name\":\"张三\",\"age\":18,\"gender\":\"男\"}";
        UserInfo userInfo = objectMapper.readValue(json, UserInfo.class);
        System.out.println(userInfo);
    }

}
