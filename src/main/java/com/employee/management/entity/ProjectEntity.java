package com.employee.management.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(indexes = {
        @Index(name = "idx_project_creation", columnList = "createdAt")
})
public class ProjectEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    @Column(nullable = false)
    private String projectName;

    @Column(nullable = false)
    private String projectDesc;

    @ManyToOne
    @JoinColumn(name = "project_lead_by")
    private SdeEntity projectHeadId;

    @ManyToMany
    @JoinTable(
            name = "project_sde_tbl",
            joinColumns = @JoinColumn(name = "prj_id"),
            inverseJoinColumns = @JoinColumn(name = "sde_id")
    )
    private Set<SdeEntity> sdeList = new HashSet<>();

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
