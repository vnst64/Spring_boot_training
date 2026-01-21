package com.example.demo.Service;

import com.example.demo.Dto.UserCreateRequest;
import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createUser(UserCreateRequest userCreateRequest){
        User newUser = new User();
        newUser.setUsername(userCreateRequest.getUsername());
        newUser.setPassword(userCreateRequest.getPassword());
        newUser.setName(userCreateRequest.getName());
        return userRepository.save(newUser);
    }

    public List<User> findAllUser(){
        return userRepository.findAll();
    }

    public User findUserById(Long userId){
        // userRepository.findById(userId) khong truc tiep tra ve 1 User ma no tra ve 1 đối tượng kiểu Optional<User>.
        // Optional<T> là 1 hộp chứa hoặc không chứa g.trị (nếu tìm thấy thì trả về gtri/k thay -> Optional rỗng) -> tránh lỗi khi cố dùng 1 g.trị null
        // .get() là phương thức của Optional<T>, nó sẽ lấy ra đối tượng (User) bên trong hộp

        return userRepository.findById(userId).orElseThrow(() -> new RuntimeException("không tìm thấy id"));
    }

    public void deleteUserById(Long userId){
        // tìm đối tượng
        // nếu không khởi tạo 1 đối tượng UserService thì không thể gọi đến phương thức tìm theo id -> sử dụng this để gọi chính nó
        User user = this.findUserById(userId);
        userRepository.delete(user);
    }

}
