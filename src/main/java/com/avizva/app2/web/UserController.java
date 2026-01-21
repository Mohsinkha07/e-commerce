package com.avizva.app2.web;

import com.avizva.app2.dao.Users;
import com.avizva.app2.logic.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {


    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<Users>> getUser(){

        return ResponseEntity.ok(userService.getUser());
    }
}
