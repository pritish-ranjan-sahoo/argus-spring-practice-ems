package com.employee.management.reposiratory;

import com.employee.management.entity.DeptEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeptEntityRepository extends JpaRepository<DeptEntity, Long> {
}