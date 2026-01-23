package com.avizva.app2.logic;

import org.springframework.stereotype.Service;

@Service
public class HealthCheck {
    public String healthCheck(){
        return "ok";
    }
}
