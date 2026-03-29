package ru.netology.netologynosql.controller;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/method-security")
public class MethodSecurityController {
    @GetMapping("/read")
    @Secured("ROLE_READ")
    public String readOnly() {
        return "Available for READ role";
    }

    @GetMapping("/write")
    @RolesAllowed("WRITE")
    public String writeOnly() {
        return "Available for WRITE role";
    }

    @GetMapping("/manage")
    @PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
    public String writeOrDelete() {
        return "Available for WRITE or DELETE role";
    }

    @GetMapping("/profile")
    @PreAuthorize("#username == authentication.name")
    public String sameUser(@RequestParam String username) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return "Access granted for " + username + " as authenticated user " + authentication.getName();
    }
}
