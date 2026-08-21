package com.employee.management.reposiratory;

import com.employee.management.entity.SdeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SdeEntityRepository extends JpaRepository<SdeEntity, Long> {
}