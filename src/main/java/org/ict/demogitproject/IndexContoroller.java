package org.ict.demogitproject;

import org.springframework.web.bind.annotation.GetMapping;

public class IndexContoroller {
    @GetMapping("/")
    public String index(){


        return "HELLO WORLD";
    }
}
