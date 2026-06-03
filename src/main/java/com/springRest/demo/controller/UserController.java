package com.springRest.demo.controller;

import com.springRest.demo.entity.User;
import com.springRest.demo.service.MyUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    MyUserDetailsService userDetailsService;


    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user){
       User user1  = userDetailsService.saveUser(user);
        return new ResponseEntity<>(user1 ,HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public Object userLogin(@RequestBody User user){
        return userDetailsService.userLogin(user);

    }

}
