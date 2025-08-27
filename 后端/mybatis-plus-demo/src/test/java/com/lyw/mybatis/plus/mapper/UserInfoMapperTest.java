package com.lyw.mybatis.plus.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.lyw.mybatis.plus.model.Userinfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class UserInfoMapperTest {
    @Autowired
    private UserInfoMapper userInfoMapper;

    @Test
    void insert(){
        Userinfo userInfo = new Userinfo();
        userInfo.setUsername("admin");
        userInfo.setPassword("123456");
        userInfo.setAge(15);
        userInfo.setPhone("45667788");
        userInfoMapper.insert(userInfo);
    }

    @Test
    void delete(){
        userInfoMapper.deleteById(5);
    }

    @Test
    void update(){
        Userinfo userInfo = new Userinfo();
        userInfo.setId(4);
        userInfo.setUsername("admin444");
        userInfo.setPassword("admin444");
        userInfo.setAge(4);
        userInfoMapper.updateById(userInfo);
    }

    @Test
    void select(){
        Userinfo userInfo = userInfoMapper.selectById(4);
        System.out.println(userInfo);
    }

    @Test
    void selectByCondition(){
        // select id, username, password, age, delete_flag from user_info where age=15 and username like "%min%"
        QueryWrapper<Userinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("id, username, password, age, delete_flag")
                .eq("age", 15)
                .like("username", "min");
        userInfoMapper.selectList(queryWrapper).forEach(System.out::println);
    }

    @Test
    void selectByCondition2(){
        QueryWrapper<Userinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(Userinfo::getId, Userinfo::getUsername, Userinfo::getPassword,
                Userinfo::getAge, Userinfo::getDeleteflag)
                .eq(Userinfo::getAge, 15)
                .like(Userinfo::getUsername, "min");
        userInfoMapper.selectList(queryWrapper).forEach(System.out::println);
    }

    @Test
    void updateByCondition(){
        Userinfo userinfo = new Userinfo();
        userinfo.setDeleteflag(1);

        //where age<20
        QueryWrapper<Userinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lt("age", 20);

        userInfoMapper.update(userinfo, queryWrapper);
    }

    @Test
    void updateByCondition2(){
        UpdateWrapper<Userinfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("delete_flag", 0)
                        .lt("age", 20);
        userInfoMapper.update(updateWrapper);
    }

    @Test
    void updateByCondition3(){
        UpdateWrapper<Userinfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("delete_flag", 0).set("age", 5)
                        .in("id", List.of(1, 2, 3));
        userInfoMapper.update(updateWrapper);
    }

    @Test
    void updateByCondition4(){
        UpdateWrapper<Userinfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.setSql("age = age+10")
                .in("id", List.of(1, 2, 3));
        userInfoMapper.update(updateWrapper);
    }

    @Test
    void updateByCondition5(){
        UpdateWrapper<Userinfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().set(Userinfo::getDeleteflag, 0)
                        .lt(Userinfo::getAge, 20);
        userInfoMapper.update(updateWrapper);
    }

    @Test
    void deleteByCondition(){
        QueryWrapper<Userinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("age", 4);
        userInfoMapper.delete(queryWrapper);
    }

    @Test
    void selectById2() {
        Userinfo userinfo = userInfoMapper.selectById2(2);
        System.out.println(userinfo);
    }

    @Test
    void selectById3() {
        Userinfo userinfo = userInfoMapper.selectById3(2);
        System.out.println(userinfo);
    }

    @Test
    void selectUserInfoByCondition() {
        QueryWrapper<Userinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lt("age", 20);
        userInfoMapper.selectUserInfoByCondition(queryWrapper).forEach(System.out::println);
    }

    @Test
    void updateById2() {
        //where id in (1,2,3)
        QueryWrapper<Userinfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("id", List.of(1,2,3));
        userInfoMapper.updateById2(10, queryWrapper);
    }
}