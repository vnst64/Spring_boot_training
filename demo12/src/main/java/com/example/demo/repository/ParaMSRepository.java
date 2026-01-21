package com.example.demo.repository;

import com.example.demo.entity.ParaMS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ParaMSRepository extends JpaRepository<ParaMS,Long>, JpaSpecificationExecutor<ParaMS> {
    // nó sẽ tìm field "id" minhf khai báo trong entity -> không khớp -> crash
    boolean existsById(Long id);

    boolean existsByMsgStandard(String msgStandard);

}
