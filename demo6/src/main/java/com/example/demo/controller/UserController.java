package com.example.demo.controller;

import com.example.demo.dto.dto_request.UserCreationRequest;
import com.example.demo.dto.dto_request.UserUpdateRequest;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// neu thang nao ma duoc dung nhieu thi cho vao @RequestMapping luon ("/user/api")
@RequestMapping("/users")
// tuong tac voi cac lop trong service
public class UserController {

    @Autowired
    private UserService userService;

    //endpoint : dich den cuoi cung cua url
    @PostMapping
    // @RequestBody map data tu phan body cua HTTP request vao 1 object (o day la User)
    // thuong di kem voi DTO, data o day can phai nhap thong qua json hoac client nhap vao (fe)
    // method co kieu du lieu la 1 object
    // chi dung trong package nen khong can public
    User createUser(@RequestBody UserCreationRequest userCreationRequest) {
        // Sau khi map data tu Dto thi goi xuong thang Service
        return userService.creatRequest(userCreationRequest);
    }

    @GetMapping
    List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}") // ->parth
    // @ParthVariable giúp map parth (userId) muốn map vào biến truyền vào (userId)
    // Hoặc có thể viết trực tiếp vào cho tường mình
    User getUserById(@PathVariable("userId") Long userId){
        return userService.getUserById(userId);
    }

//    @PutMapping("api/{userId}")
//    User updateUser(@PathVariable("userId") Long userId,@RequestBody UserUpdateRequest userUdateRequest){
//        return userService.updateUser(userId,userUdateRequest);
//    }

    @DeleteMapping("/{userId}")
    void deleteUser(@PathVariable("userId") Long userId){
        userService.deleteUser(userId);
        System.out.println("Xóa thành công");
    }

}


