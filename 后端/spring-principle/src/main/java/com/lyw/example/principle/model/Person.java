package com.lyw.example.principle.model;

public class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    private void printNum(Integer num) {
        System.out.println(num);
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                '}';
    }
}
