package org.example.cicddemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CICDController {

    @GetMapping("/cicdtest")
    public String ciCdTest(){
        return "CI-CD-First!";
    }
}
