package com.telusko.DemoApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    @Autowired
    Computer comp;
    public void build() {

        comp.compile();

        System.out.println("Working on HashedIn Development");
    }
}