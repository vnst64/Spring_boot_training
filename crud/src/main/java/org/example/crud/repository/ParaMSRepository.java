package org.example.crud.repository;

import org.example.crud.entity.ParaMS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParaMSRepository extends JpaRepository<ParaMS,Long> {
  boolean existsByMsgStandard(String msgStandard);
}
