/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.todo.service;

import com.example.todo.entity.User;
import com.example.todo.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

/**
 *
 * @author jcs
 */
@ApplicationScoped
public class UserService {
    @Inject
    private UserRepository repo;
    
    public List<User> getAllUsers(){
        return repo.findAll();
        
    }
}
