package com.lyw.mybatis.controller;

import com.lyw.mybatis.model.UserInfo;
import com.lyw.mybatis.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/user")
@RestController
public class UserInfoController {

    @Autowired
    private UserService userService;

    @RequestMapping("/getAllUser")
    public List<UserInfo> getAllUser() {
        return  userService.getAllUser();
    }

    @RequestMapping("/getUserInfoById")
    public UserInfo getUserInfoById(Integer id) {
        return  userService.getUserInfoById(id);
    }

    /**
     * 登录接口
     * @return  true: 密码正确, false: 密码错误
     */
    @RequestMapping("/login")
    public boolean login(String userName, String password) {
        UserInfo userInfo = userService.queryUserByUserNameAndPassword(userName, password);
        return userInfo ==null ? false : true;
    }
}
