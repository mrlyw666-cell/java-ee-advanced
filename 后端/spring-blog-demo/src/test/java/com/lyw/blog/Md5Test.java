package com.lyw.blog;

import com.lyw.blog.common.util.SecurityUtil;
import org.junit.jupiter.api.Test;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class Md5Test {


    @Test
    public void encrypt() {
        String password = "123456";
        String salt = UUID.randomUUID().toString().replace("-", "");
        System.out.println(salt);
        String s2 = DigestUtils.md5DigestAsHex((salt+password).getBytes(StandardCharsets.UTF_8));
        System.out.println(s2);
    }

    @Test
    public void check(){
        String sqlPassword = "23eb15e5d1ea4fe286cc8b886624111420738763f7f062801fec3c342fe90f2c";
        String inputPassword = "123456";
        String salt = sqlPassword.substring(0,32);
        String s = DigestUtils.md5DigestAsHex((salt + inputPassword).getBytes(StandardCharsets.UTF_8));
        System.out.println(sqlPassword.equals(salt+s));
    }

    @Test
    void test(){
        String encrypt = SecurityUtil.encrypt("123456");
        System.out.println(encrypt);
        boolean verify = SecurityUtil.verify("1234", encrypt);
        System.out.println(verify);

    }
}
