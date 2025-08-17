package com.lyw.ioc.v2;

public class FrameWork {

    private Bottom bottom;

    public FrameWork(Bottom bottom) {
        this.bottom = bottom;
        System.out.println("FrameWork init...");
    }
}
