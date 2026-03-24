package com.example.cyber2demoproject;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {

    @GetMapping("/")
    public String helloOidc(@AuthenticationPrincipal OidcUser principal) {
        if (principal != null) {
            return "Hello, " + principal.getFullName() + "! Welcome to the OIDC App." + "Your email is: "+ principal.getEmail();
        }
        return "Hello, Guest!";
    }
}
