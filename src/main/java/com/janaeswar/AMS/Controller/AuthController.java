package com.janaeswar.AMS.Controller;

import com.janaeswar.AMS.Service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(
            value = "/login",
            consumes = "application/x-www-form-urlencoded"
    )
    public String login(
            @RequestParam String email,
            @RequestParam String password) {

        return authService.login(email, password);
    }
}
