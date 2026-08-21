package com.employee.management.entity;


import com.employee.management.entity.type.DeptType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.catalina.User;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HrEntity {

    @Id
    private Long hrId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "hr_id", nullable = false)
    private UserEntity user;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<DeptType> hiringDepts = new HashSet<>();

    @Column(nullable = false)
    private int salary;
}
