package com.lyw.ioc.v2;

public class Tire {

    int size;
    String color;
    public Tire(int size, String color) {
        this.size = size;
        System.out.println("Tire Init, size = " + size + ", color = " + color);
    }
}
