package com.auth_system.controller;

import com.auth_system.entity.User;
import com.auth_system.security.JwtUtil;
import com.auth_system.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final UserService userService ;

    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){
        User dbUser= userService.findByUsername(user.getUsername());
        if(dbUser != null && dbUser.getPassword().equals(user.getPassword())){
            return jwtUtil.generateToken(user.getUsername());
        }
        throw new RuntimeException("Invalid Credentials");
    }

    @GetMapping("/user")
    public String user(){
        return "Hello User";
    }

    @GetMapping("/admin")
    public String admin(){
        return "Hello admin";
    }
}
