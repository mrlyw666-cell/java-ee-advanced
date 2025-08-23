package com.lyw.ioc.v1;

import com.lyw.ioc.v1.Tire;

public class Bottom {

    private Tire tire;

    public Bottom(int size) {
        this.tire = new Tire(size);
        System.out.println("Bottom Init");
    }
}
