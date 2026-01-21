package com.example.demo.Controller;

import com.example.demo.Dto.UserCreateRequest;
import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class    UserController {
    @Autowired
    private UserService userService;

    //thêm
    @PostMapping("/add_user")

    User createUser(@RequestBody UserCreateRequest userCreateRequest){
        return  userService.createUser(userCreateRequest);
    }


    @GetMapping
    List<User> findAll(){

        return userService.findAllUser();
    }

    @DeleteMapping("/{userId}")
    void deleteUserById(@PathVariable Long userId){
        userService.deleteUserById(userId);
        System.out.println("Bạn đã xóa user với id: "+userId);
    }



}
