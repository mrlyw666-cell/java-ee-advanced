package com.lyw.ioc.v1;

public class Tire {

    int size;

    public Tire(int size) {
        this.size = size;
        System.out.println("Tire Init, size = " + size);
    }
}
