package com.praneeth.Controller;

import com.praneeth.model.User;
import com.praneeth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.praneeth.dto.LoginRequest;

import java.util.Map;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // allows frontend access
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {
        String result = userService.loginUser(request.getEmail(), request.getPassword());

        if (result.equals("User not found!") || result.equals("Invalid password!")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(result);
        }

        return ResponseEntity.ok().body(Map.of("token", result));
    }

    @GetMapping("/api/user/dashboard")
    public ResponseEntity<String> getDashboard() {
        return ResponseEntity.ok("This is secure dashboard data!");
    }


}