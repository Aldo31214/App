/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package com.example.todo.web;

import com.example.todo.entity.User;
import com.example.todo.service.UserService;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author jcs
 */
@Named(value = "userController")
@ViewScoped
//@Setter
//@Getter
public class UserController implements Serializable{
    
    private List<User> users = new ArrayList();

    @Inject
    private UserService service;
    
    @PostConstruct
    private void init(){
        System.out.println("@@@ users: " + users.size());
        users = service.getAllUsers();
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }
    
    
}
