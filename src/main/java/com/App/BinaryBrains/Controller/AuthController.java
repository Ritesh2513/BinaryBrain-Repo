package com.App.BinaryBrains.Controller;

import com.App.BinaryBrains.Entity.User;
import com.App.BinaryBrains.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/bb/auth")
public class AuthController {

    private final UserService userService;

    // register new user
    @PostMapping("/register")
    public User registerUser(@RequestBody User user){
        return userService.resisteruser(user);
    }

    // login user ::: pasword validation is pending , will be daone after
    @PostMapping("/login")
     public User login(@RequestParam String email){
        return userService.getUserByEmail(email);
     }


}
