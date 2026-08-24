package com.employee.management.filters;

import com.employee.management.entity.UserEntity;
import com.employee.management.reposiratory.UserEntityRepository;
import com.employee.management.utils.JwtUtil;
import com.employee.management.utils.RolePermissionMapping;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;
import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserEntityRepository userEntityRepository;

    // Responsible for propagating global exception handler to filter layer
    private final HandlerExceptionResolver handlerExceptionResolver;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try{
            final String accessToken  = request.getHeader("Authorization");
            if(accessToken==null || !accessToken.startsWith("Bearer")){
                filterChain.doFilter(request,response);
                return;
            }
            String jwtToken = accessToken.split("Bearer ")[1];
            String username = jwtUtil.verifyToken(jwtToken);
            if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
                UserEntity principle = userEntityRepository.findByUsername(username).orElseThrow();
                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken
                        = new UsernamePasswordAuthenticationToken(principle.getUsername(),null, RolePermissionMapping.getAllAuthorities(principle.getRoles())); //RolePermissionMapping.getAllAuthorities(principle.getRoles())
                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
            }
            filterChain.doFilter(request,response);
        } catch (Exception ex){
            handlerExceptionResolver.resolveException(request,response,null,ex);
        }
    }
}
