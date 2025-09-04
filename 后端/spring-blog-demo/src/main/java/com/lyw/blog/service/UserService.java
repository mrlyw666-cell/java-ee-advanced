package com.lyw.blog.service;

import com.lyw.blog.pojo.request.UserLoginRequest;
import com.lyw.blog.pojo.response.UserInfoResponse;
import com.lyw.blog.pojo.response.UserLoginResponse;

public interface UserService {
    UserLoginResponse checkPassword(UserLoginRequest userLoginRequest);

    UserInfoResponse getUserInfo(Integer userId);

    UserInfoResponse getAuthorInfo(Integer blogId);
}
