package com.example.demo.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
/**
 * Main controller responsible for routing users to their specific dashboards
 * based on their assigned security roles.
 */
@Controller
public class MainController {
    @GetMapping("/")
    public String redirectToMain(Authentication auth) {
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_PROMOTER"))) {
            return "redirect:/topics/all";
        }

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_OZ"))) {
            return "redirect:/main/all";
        }
        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_STUDENT"))) {
            return "redirect:/student/main";
        }

        if (auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_PRODZIEKAN"))) {
            return "redirect:/prodziekan/main";
        }

        return "redirect:/login";
    }
}
