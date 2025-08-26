package com.lyw.mybatis.mapper;

import com.lyw.mybatis.model.UserInfo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserInfoMapperTest {

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Test
    void selectAll() {
        System.out.println(userInfoMapper.selectAll());
    }

    @BeforeEach
    void setUp() {
        System.out.println("before....");
    }

    @AfterEach
    void tearDown() {
        System.out.println("after....");
    }

    @Test
    void selectAllById() {
        System.out.println(userInfoMapper.selectAllById(4));
    }
    @Test
    void selectAllById3() {
        System.out.println(userInfoMapper.selectAllById3(4));
    }

    @Test
    void selectAllById2() {
        System.out.println(userInfoMapper.selectAllById2(4));
    }

//    @Test
//    void selectAll2() {
//        System.out.println(userInfoMapper.selectAll2());
//    }

    @Test
    void selectByNameAndPassword() {
        userInfoMapper.selectByNameAndPassword("zhangsan123", "zhangsan")
                .stream().forEach(x-> System.out.println(x));
    }

    @Test
    void selectByNameAndPassword2() {
//        userInfoMapper.selectByNameAndPassword2("zhangsan123", "zhangsan")
//                .stream().forEach(x-> System.out.println(x));

        userInfoMapper.selectByNameAndPassword2("' or 1='1", "zhangsan")
                .stream().forEach(x-> System.out.println(x));
    }

    @Test
    void insertUser() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("username3");
        userInfo.setPassword("password3");
        userInfo.setAge(4);
        Integer result = userInfoMapper.insertUser(userInfo);
        System.out.println("影响行数:"+ result + ", id:"+ userInfo.getId());
    }

    @Test
    void insertUser2() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("username3");
        userInfo.setPassword("password3");
        userInfo.setAge(4);
        Integer result = userInfoMapper.insertUser2(userInfo);
        System.out.println("影响行数:"+ result + ", id:"+ userInfo.getId());
    }

    @Test
    void deleteUser() {
        userInfoMapper.deleteUser(9);
    }

    @Test
    void updateUser() {
        UserInfo userInfo = new UserInfo();
        userInfo.setId(8);
        userInfo.setDeleteFlag(1);
        userInfo.setPhone("12233356666");
        userInfoMapper.updateUser(userInfo);
    }

    @Test
    void selectUserInfoByOrder() {
        userInfoMapper.selectUserInfoByOrder("asc").stream().forEach(x-> System.out.println(x));
    }

    @Test
    void selectUserInfoByLike() {
        userInfoMapper.selectUserInfoByLike("username").stream().forEach(x-> System.out.println(x));
    }

    @Test
    void insertUser3() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("username10");
        userInfo.setPassword("password10");
        userInfo.setAge(10);
        userInfo.setGender(1);
//        userInfo.setPhone("1007");
        userInfoMapper.insertUser3(userInfo);
    }
}