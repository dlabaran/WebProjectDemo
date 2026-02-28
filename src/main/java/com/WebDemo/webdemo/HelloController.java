package com.WebDemo.webdemo;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {


    @GetMapping("/hello")
    public HelloResponse hello(){
        return  new HelloResponse("Hello World!");
    }

    @PostMapping("/hello")
    public HelloResponse helloPost(@RequestBody String name){
        return  new HelloResponse("Hello " + name + "!");
    }

}

