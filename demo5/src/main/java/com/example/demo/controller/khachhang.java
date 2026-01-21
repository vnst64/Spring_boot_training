package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class khachhang {
    //Để client cos thể gửi request đến tầng presntation thì phải thông qua API
    // API có cấu trúc là 1 url : http://localhost/khachhang/khachhang
    @RequestMapping("khachhang") //-- endpoint
    public String khachhangList(){
        return "khachhang-view";
    }



}
