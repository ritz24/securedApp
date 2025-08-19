package com.example.crud.service;

import org.springframework.stereotype.Service;

@Service
public class KeyCloakIntegration {

    public boolean validate(String token){
        return true;
    }
}
