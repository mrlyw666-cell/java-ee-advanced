package com.lyw.mybatis.unittest;

import org.junit.jupiter.api.Test;

//@SpringBootTest
public class AaaaTest {

    @Test
    void test(){
        int code = 5;
        switch (code){
            case 1:
                System.out.println(11);
                break;
            case 2:
                System.out.println(22);
                break;
            case 3:
                System.out.println(33);
                break;
            default:
                System.out.println(code);
        }
    }
}
