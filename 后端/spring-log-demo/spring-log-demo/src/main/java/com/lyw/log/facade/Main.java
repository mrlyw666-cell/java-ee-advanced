package com.lyw.log.facade;

// 外观模式(门面模式)
public class Main {

    public static void main(String[] args) {
        FacadeClient facadeClient = new FacadeClient();
        facadeClient.on();
        facadeClient.off();
    }
}
