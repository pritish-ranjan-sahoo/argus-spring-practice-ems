package com.employee.management.reposiratory;

import com.employee.management.entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectEntityRepository extends JpaRepository<ProjectEntity, Long> {
}