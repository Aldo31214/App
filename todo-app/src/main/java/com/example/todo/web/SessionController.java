package com.example.todo.web;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.Serializable;

@Named
@SessionScoped
@Slf4j
public class SessionController implements Serializable {
    private SessionUser currentUser;

    public SessionUser getCurrentUser() {
        return currentUser;
    }

    public boolean isAuthenticated() {
        return currentUser != null;
    }

    public boolean isVendedor() {
        return currentUser != null && "VENDEDOR".equalsIgnoreCase(currentUser.getRol());
    }

    public boolean isComprador() {
        return currentUser != null && "COMPRADOR".equalsIgnoreCase(currentUser.getRol());
    }

    public void login(SessionUser user) {
        this.currentUser = user;
    }

    public String requireLogin() throws IOException {
        if (!isAuthenticated()) {
            return "/login?faces-redirect=true";
        }
        return null;
    }

    public String logout() {
        log.info("Cierre de sesión: {}", currentUser == null ? "sin usuario" : currentUser.getUsername());
        currentUser = null;
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/login?faces-redirect=true";
    }
}