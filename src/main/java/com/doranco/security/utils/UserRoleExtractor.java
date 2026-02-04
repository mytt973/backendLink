package com.doranco.security.utils;

import com.doranco.security.enums.RoleEnum;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class UserRoleExtractor {
    static public boolean isUserAdmin(Authentication authentication){
        boolean isProf = false;
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        for (GrantedAuthority authority : authorities){
            if (authority.getAuthority().equals(RoleEnum.ADMIN.toString()))
                isProf = true;
        }
        return isProf;
    }

    static public boolean isUser(Authentication authentication){
        boolean isStudent = false;
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        for (GrantedAuthority authority : authorities){
            if (authority.getAuthority().equals(RoleEnum.USER.toString()))
                isStudent = true;
        }
        return isStudent;
    }
}
