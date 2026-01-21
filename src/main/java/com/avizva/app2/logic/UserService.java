package com.avizva.app2.logic;

import com.avizva.app2.dao.Users;
import com.avizva.app2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {


    @Autowired
    UserRepository userRepository;

    public List<Users> getUser(){
        return userRepository.findAll();
    };

}
