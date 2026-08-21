package com.employee.management.service.impl;

import com.employee.management.entity.UserEntity;
import com.employee.management.reposiratory.UserEntityRepository;
import com.employee.management.utils.RolePermissionMapping;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserEntityRepository userEntityRepository;

    @Override
    public UserDetails loadUserByUsername(String canBeUsernameOrEmail) throws UsernameNotFoundException {
        UserEntity userEntity = userEntityRepository
                .findByUsernameOrEmail(canBeUsernameOrEmail,canBeUsernameOrEmail)
                .orElseThrow(()-> new UsernameNotFoundException("User not found with username/email: "+canBeUsernameOrEmail));
        UserDetails user = User
                .builder()
                .username(userEntity.getUsername())
                .password(userEntity.getPassword())
                .roles(userEntity
                        .getRoles()
                        .stream()
                        .map(x -> x.name())
                        .toList()
                        .toArray(new String[0])
                )
                .authorities(RolePermissionMapping.getAllAuthorities(userEntity.getRoles()))
                .build();

        return user;
    }
}
