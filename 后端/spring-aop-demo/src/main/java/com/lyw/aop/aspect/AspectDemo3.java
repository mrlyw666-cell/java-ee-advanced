package com.lyw.aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;

@Slf4j
@Order(5)
@Aspect
//@Component
public class AspectDemo3 {

    @Before("execution(* com.lyw.aop.controller.*.*(..))")
    public void doBefore() {
        log.info("AspectDemo3 doBefore....");

    }
    @After("execution(* com.lyw.aop.controller.*.*(..))")
    public void doAfter() {
        log.info("AspectDemo3 doAfter....");
    }

}
