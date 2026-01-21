package com.example.demo.service;

import com.example.demo.dto.dto_request.UserCreationRequest;
import com.example.demo.dto.dto_request.UserUpdateRequest;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class UserService {
    // goi xuong layer repo nen can tiem tu repo vao
    @Autowired
    UserRepository userRepository;

    public User creatRequest(UserCreationRequest request){
        User user = new User();
        user.setName(request.getName());
        user.setPassword(request.getPassword());
        user.setPhone(request.getPhone());
        user.setEmail(request.getEmail());

        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User getUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!"));
               // biểu thức lamda báo lỗi nếu không tìm thấy
    }

    public User updateUser(Long userId, UserUpdateRequest userUpdateRequest){
        User user = getUserById(userId);
        user.setName(userUpdateRequest.getName());
        user.setPassword(userUpdateRequest.getPassword());
        user.setPhone(userUpdateRequest.getPhone());
        user.setEmail(userUpdateRequest.getEmail());
        return userRepository.save(user);
    }

    public void deleteUser(Long userId){
        userRepository.deleteById(userId);
    }
}
