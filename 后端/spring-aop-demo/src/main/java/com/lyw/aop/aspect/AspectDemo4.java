package com.lyw.aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;

@Slf4j
@Aspect
@Order(1)
//@Component
public class AspectDemo4 {

    @Before("execution(* com.lyw.aop.controller.*.*(..))")
    public void doBefore() {
        log.info("AspectDemo4 doBefore....");

    }
    @After("execution(* com.lyw.aop.controller.*.*(..))")
    public void doAfter() {
        log.info("AspectDemo4 doAfter....");
    }

}
