package com.codegnan.app.arsbackend.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.codegnan.app.arsbackend.entity.User;
import com.codegnan.app.arsbackend.service.UserService;


@RestController
@RequestMapping("/api/auth")
public class AuthController {


    @Autowired
    private UserService userService;


    // SIGN UP API
    @PostMapping("/register")
    public String register(@ModelAttribute User user) {

        return userService.registerUser(user);
    }



    // SIGN IN API
//    @PostMapping("/login")
//    public String login(
//            @RequestParam String email,
//            @RequestParam String password){ return userService.loginUser(
//
//
//       
//                email,
//                password);
//
//    }

}