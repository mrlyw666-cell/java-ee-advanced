package com.lyw.ioc.v2;

public class Car {

    private FrameWork frameWork;

    public Car(FrameWork frameWork) {
        this.frameWork = frameWork;
        System.out.println("Car is created...");
    }
    public void run() {
        System.out.println("Car is running...");
    }
}
