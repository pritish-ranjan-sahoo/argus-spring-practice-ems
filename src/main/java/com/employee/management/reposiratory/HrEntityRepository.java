package com.employee.management.reposiratory;

import com.employee.management.entity.HrEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HrEntityRepository extends JpaRepository<HrEntity, Long> {
}