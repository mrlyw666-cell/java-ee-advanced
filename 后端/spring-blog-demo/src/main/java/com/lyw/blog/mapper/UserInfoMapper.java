package com.lyw.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lyw.blog.pojo.dataobject.UserInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {
}
