package com.lyw.example.principle;

import com.lyw.config.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;

//@EnableBitConfig
//@Import(MySelector.class)
//@Import({BiteConfig.class, BiteConfig2.class})
//@ComponentScan(basePackages = "com.bit.config")
@Import(MyRegistrar.class)
@SpringBootApplication
public class SpringPrincipleApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringPrincipleApplication.class, args);
		BiteConfig bean = context.getBean(BiteConfig.class);
		bean.study();

//		BiteConfig2 bean2 = context.getBean(BiteConfig2.class);
//		bean2.study();
	}

}
