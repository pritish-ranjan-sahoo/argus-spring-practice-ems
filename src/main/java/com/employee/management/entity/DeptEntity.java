package com.employee.management.entity;


import com.employee.management.entity.type.DeptType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeptEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deptId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private DeptType deptName;

    private String deptDesc;

    @OneToOne
    @JoinColumn(name = "Dept_Head" , unique = true)
    private UserEntity deptHead;

    @OneToMany(mappedBy = "currentDept", cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    private Set<UserEntity> employees = new HashSet<>();
}
