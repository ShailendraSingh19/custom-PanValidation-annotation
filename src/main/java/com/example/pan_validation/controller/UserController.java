package com.example.pan_validation.controller;

import com.example.pan_validation.model.User;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @PostMapping("/validate")
    public String validatePan(@RequestBody @Valid User user) {
        return "✅ Valid PAN: " + user.getPan();
    }
}
