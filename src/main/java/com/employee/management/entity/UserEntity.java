package com.employee.management.entity;

import com.employee.management.entity.type.DeptType;
import com.employee.management.entity.type.RoleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.security.core.GrantedAuthority;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, unique = true)
    private String username;

    @Column( unique = true )
    private String email;

    private String fullName;

    @Column(nullable = false)
    private String password;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Set<RoleType> roles = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "current_dept", nullable = false)
    private DeptEntity currentDept;

    @OneToMany(mappedBy = "appliedBy", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private Set<LeaveApplicationEntity> leaves = new HashSet<>();

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
