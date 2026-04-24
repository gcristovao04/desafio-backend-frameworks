package com.example.javaspringboot.services;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    public String getUsers(){
        return "Lista de usuários";
    }
}