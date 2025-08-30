package com.lyw.aop.proxy;

public class RealHouseSubject implements HouseSubject {
    @Override
    public void saleHouse() {
        System.out.println("我是房东, 我卖房");
    }

    @Override
    public void rentHouse() {
        System.out.println("我是房东, 我出租房子");
    }
}
