package com.employee.management.reposiratory;

import com.employee.management.entity.LeaveApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveApplicationEntityRepository extends JpaRepository<LeaveApplicationEntity, Long> {
}