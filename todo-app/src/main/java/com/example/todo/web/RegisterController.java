package com.example.todo.web;

import com.example.todo.service.AuthService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.extern.slf4j.Slf4j;

@Named
@RequestScoped
@Slf4j
public class RegisterController {
    private String username;
    private String nombre;
    private String password;
    private String confirmPassword;

    @Inject AuthService authService;
    @Inject SessionController sessionController;
    @Inject TiendaController tiendaController;

    public String register() {
        if (password == null || !password.equals(confirmPassword)) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Registro inválido", "Las contraseñas no coinciden."));
            return null;
        }
        try {
            var user = authService.register(username, nombre, password);
            sessionController.login(new SessionUser(user.getId(), user.getUsername(), user.getNombre()));

            if (tiendaController != null) {
                String destinoTienda = tiendaController.consumirDestinoPostLogin();
                if (destinoTienda != null) {
                    return destinoTienda;
                }
            }
            return "/todos?faces-redirect=true";
        } catch (IllegalArgumentException e) {
            log.warn("Registro rechazado: {}", e.getMessage());
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Registro inválido", e.getMessage()));
            return null;
        }
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
}