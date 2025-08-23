package com.lyw.ioc.v1;

import com.lyw.ioc.v1.Bottom;

public class FrameWork {

    private Bottom bottom;

    public FrameWork(int size) {
        this.bottom = new Bottom(size);
        System.out.println("FrameWork init");
    }
}
