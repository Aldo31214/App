package com.example.todo.web;

import com.example.todo.entity.User;
import com.example.todo.service.AuthService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

@Named
@RequestScoped
@Slf4j
public class LoginController {
    private String username;
    private String password;

    @Inject
    private AuthService authService;

    @Inject
    private SessionController sessionController;

    @Inject
    private TiendaController tiendaController;

    public String login() {
        Optional<User> authenticated = authService.authenticate(username, password);
        if (authenticated.isEmpty()) {
            FacesContext ctx = FacesContext.getCurrentInstance();
            if (ctx != null) {
                ctx.addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Usuario o contraseña incorrectos.", null));
            }
            return null;
        }
        User user = authenticated.get();
        sessionController.login(new SessionUser(
                user.getId(), user.getUsername(), user.getNombre(), user.getRol()));

        if (tiendaController != null) {
            String destinoTienda = tiendaController.consumirDestinoPostLogin();
            if (destinoTienda != null) {
                return destinoTienda;
            }
        }
        return "/todos?faces-redirect=true";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}