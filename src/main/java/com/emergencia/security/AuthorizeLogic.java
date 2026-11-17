package com.emergencia.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AuthorizeLogic {

    public boolean hasAccess(String path) {
        boolean hasAccess = false;

        String methodRole = switch (path) {
            case "findAll", "listPage" -> "ADMINISTRADOR,OPERADOR_DEFENSA_CIVIL,BRIGADISTA";
            case "findById", "getById" -> "ADMINISTRADOR,OPERADOR_DEFENSA_CIVIL,BRIGADISTA,CIUDADANO";
            default -> "ADMINISTRADOR";
        };

        String[] methodRoles = methodRole.split(",");
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        log.info("Username is: {}", auth.getName());

        for (GrantedAuthority ga : auth.getAuthorities()) {
            String roleUser = ga.getAuthority().replace("ROLE_", "");
            log.info("Role is: {}", roleUser);

            for (String role : methodRoles) {
                if (roleUser.equalsIgnoreCase(role)) {
                    hasAccess = true;
                    break;
                }
            }
        }

        return hasAccess;
    }
}
