package com.lyw.ioc.v1;

import com.lyw.ioc.v1.FrameWork;

public class Car {

    private FrameWork frameWork;

   public Car(int size) {
       this.frameWork = new FrameWork(size);
       System.out.println("Car is created...");
   }
    public void run() {
        System.out.println("Car is running...");
    }
}
