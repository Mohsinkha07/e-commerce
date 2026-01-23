package com.avizva.app2.web;

import com.avizva.app2.dao.Users;
import com.avizva.app2.logic.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/seller")
public class SellerController {

    private final UserService userService;

    public SellerController(UserService userService) {
        this.userService = userService;
    }

    public ResponseEntity<List<Users>> getAllSeller(){
        List<Users> usersList = userService.getUser();
        if(usersList == null){
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(usersList);
    }
}
