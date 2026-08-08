package org.ict.demogitproject;

import org.springframework.web.bind.annotation.GetMapping;

import java.sql.SQLOutput;

public class IndexContoroller {
    @GetMapping("/")
    public String index(){
        System.out.println("Hello World");
        return "HELLO WORLD";
    }
}
