package com.employee.management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SdeEntity {
    @Id
    private Long techId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "sde_id", nullable = false)
    private UserEntity user;

    private List<String> skills = new ArrayList<>();

    @ManyToMany(mappedBy = "sdeList")
    private Set<ProjectEntity> projects = new HashSet<>();

}
