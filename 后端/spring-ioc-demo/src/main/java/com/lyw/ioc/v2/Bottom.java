package com.lyw.ioc.v2;

public class Bottom {

    private Tire tire;

    public Bottom(Tire tire) {
        this.tire = tire;
        System.out.println("Bottom Init");
    }
}
