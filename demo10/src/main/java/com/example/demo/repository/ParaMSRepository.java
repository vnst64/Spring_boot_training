package com.example.demo.repository;

import com.example.demo.entity.ParaMS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestParam;

public interface ParaMSRepository extends JpaRepository<ParaMS,Long> {

    //Kiểm tra xem có tên nào tồn tại không
    boolean existsById(Long id);

    boolean existsByMsgStandard(String msgStandard);


}
