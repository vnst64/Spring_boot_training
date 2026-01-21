package org.example.demo9.repository;

import org.example.demo9.entity.ParaMS;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParaMSRepository extends JpaRepository<ParaMS,Long> {
    boolean existsById(Long Id);

    boolean existsByMsgStandard(String msgStandard);
}
