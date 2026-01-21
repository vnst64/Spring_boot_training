package com.example.demo.repository;

import com.example.demo.Enum.Status;
import com.example.demo.entity.ParaMS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ParaMSRepository extends JpaRepository<ParaMS,Long>, JpaSpecificationExecutor<ParaMS> {
    boolean existsByMsgStandard(String msgStandard);

    boolean existsById(Long Id);
}
