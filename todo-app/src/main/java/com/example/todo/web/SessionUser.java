package com.example.todo.web;

import java.io.Serializable;

public class SessionUser implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String username;
    private String nombre;
    private String rol;

    public SessionUser() {
        this.rol = "COMPRADOR";
    }

    public SessionUser(Long id, String username, String nombre) {
        this(id, username, nombre, "COMPRADOR");
    }

    public SessionUser(Long id, String username, String nombre, String rol) {
        this.id = id;
        this.username = username;
        this.nombre = nombre;
        this.rol = (rol == null || rol.isBlank()) ? "COMPRADOR" : rol.trim().toUpperCase();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = (rol == null || rol.isBlank()) ? "COMPRADOR" : rol.trim().toUpperCase();
    }
}