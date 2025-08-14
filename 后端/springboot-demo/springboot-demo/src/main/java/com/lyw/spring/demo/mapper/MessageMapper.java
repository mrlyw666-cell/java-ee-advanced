package com.lyw.spring.demo.mapper;


import com.lyw.spring.demo.model.MessageInfo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MessageMapper {

    /**
     * 查询所有留言信息
     */
    @Select("select * from message_info where delete_flag = 0")
    List<MessageInfo> queryAll();

    /**
     * 发送留言 保存到数据库
     */
    @Insert("insert into message_info (`from`, `to`, message) values (#{from}, #{to}, #{message})")
    Integer insert(MessageInfo messageInfo);
}
