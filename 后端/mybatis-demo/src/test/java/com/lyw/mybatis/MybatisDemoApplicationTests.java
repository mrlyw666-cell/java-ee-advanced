package com.lyw.mybatis;

import com.lyw.mybatis.mapper.UserInfoMapper;
import com.lyw.mybatis.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootTest
class MybatisDemoApplicationTests {

	@Autowired
	private ApplicationContext context;

	@Test
	void contextLoads() {
		UserInfoMapper bean = context.getBean(UserInfoMapper.class);
//		bean.selectAll().stream().forEach(x-> System.out.println(x));
		List<UserInfo> userInfos = bean.selectAll();
		for (UserInfo userInfo: userInfos) {
			System.out.println(userInfo );
		}

//		List<UserInfo> collect = userInfos.stream().filter(x -> x.getGender() == 1).collect(Collectors.toList());
	}

	@Test
	void contextLoads2() {
		UserInfoMapper bean = context.getBean(UserInfoMapper.class);
		bean.selectAll().stream().forEach(x-> System.out.println(x));
	}

	@Test
	void contextLoads3() {
		UserInfoMapper bean = context.getBean(UserInfoMapper.class);
		bean.selectAll().stream().forEach(x-> System.out.println(x));
	}

}
