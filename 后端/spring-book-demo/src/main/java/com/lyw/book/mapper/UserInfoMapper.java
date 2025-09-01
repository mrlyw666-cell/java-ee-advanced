package com.lyw.book.mapper;

import com.lyw.book.model.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserInfoMapper {

    @Select("select * from user_info WHERE user_name = #{name}")
    UserInfo queryUserInfoByName(String name);
}
