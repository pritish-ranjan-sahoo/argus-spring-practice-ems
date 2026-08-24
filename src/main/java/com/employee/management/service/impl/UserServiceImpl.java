package com.employee.management.service.impl;


import com.employee.management.dto.LogInDto;
import com.employee.management.dto.LoginResponseDto;
import com.employee.management.dto.SignUpDto;
import com.employee.management.dto.SignUpResponseDto;
import com.employee.management.entity.DeptEntity;
import com.employee.management.entity.UserEntity;
import com.employee.management.entity.type.RoleType;
import com.employee.management.reposiratory.DeptEntityRepository;
import com.employee.management.reposiratory.UserEntityRepository;
import com.employee.management.service.UserService;
import com.employee.management.utils.JwtUtil;
import com.sun.jdi.request.DuplicateRequestException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final UserEntityRepository userEntityRepository;
    private final DeptEntityRepository deptEntityRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public SignUpResponseDto createNewUser(SignUpDto newUser) {
        UserEntity user = userEntityRepository
                .findByUsernameOrEmail(newUser.getUsername(), newUser.getEmail())
                .orElse(null);
        if (user != null) {
            throw new DuplicateRequestException(newUser.getUsername());
        }
        user = modelMapper.map(newUser, UserEntity.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        user.getRoles().add(RoleType.HR);
        user.getRoles().addAll(Set.of(RoleType.USER, RoleType.ADMIN));
        DeptEntity de = deptEntityRepository.findById(newUser.getDeptId()).orElseThrow(() -> new BadCredentialsException("DeptId: "+newUser.getDeptId()));
        user.setCurrentDept(de);
        user = userEntityRepository.save(user);

        SignUpResponseDto response = modelMapper.map(user, SignUpResponseDto.class);
        response.setAccessToken(jwtUtil.generateJwtToken(user));
        response.setDeptName(de.getDeptName().name());
        return response;

    }

    @Override
    public LoginResponseDto getUser(LogInDto user) {
        if (user.getEmail() == null && user.getUsername() == null) {
            throw new BadCredentialsException("username: " + user.getUsername() + " & Email: " + user.getEmail());
        }
        String userCredential = (user.getUsername() != null) ? user.getUsername() : user.getEmail();
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userCredential, user.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserEntity foundUser = userEntityRepository
                .findByUsername(authentication.getName())
                .orElseThrow(() ->
                        new UsernameNotFoundException(user.getUsername())
                );
        LoginResponseDto response = modelMapper.map(foundUser, LoginResponseDto.class);
        response.setAccessToken(jwtUtil.generateJwtToken(foundUser));
        response.setDeptName(foundUser.getCurrentDept().getDeptName().name());
        return response;
    }
}
