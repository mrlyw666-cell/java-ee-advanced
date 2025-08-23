package com.lyw.ioc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
public class Student {

    private String name;

    private Integer age;

}
