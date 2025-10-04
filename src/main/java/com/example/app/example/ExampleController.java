package com.example.app.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ExampleController {

    @RequestMapping("/home")
    public String Home(Model page){
        page.addAttribute("username","Hemanth");
        return "home.html";
    }
    @RequestMapping("/product")
   public String fn1(@RequestParam(required = false) String name , Model page){
        page.addAttribute("username",name);
        System.out.println("Hahaha");
        return "product.html";
    }

    @RequestMapping("/product/{name}")
    public String fn2(@PathVariable String name , Model page){
        page.addAttribute("username",name);
        System.out.println("Hahaha");
        return "product.html";
    }
}
/*
* Request Params and Path variables to send the data from client to the server
* Use Params when there are more than two and optional data
* Use Path Variables when they are mandatory and good for optional use
*
* /home?color=blue&product=iphone&ram=12  -> Request Param's
*
* /home/color/product/ram -> this is a Request Path Variables
* /home/blue/iphone/12
*
*
* and also there is another way to send the data from the client through post request
*
*
*
* */