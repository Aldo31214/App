/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.example.todo.web;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author jcs
 */
public class SessionUserTest {
    

    @Test
    public void testSessionUser() {
        System.out.println("getId");
        SessionUser instance = new SessionUser(2L, "maria", "MariaLopez");
        
        assertNotNull(instance);
        assertEquals(2L, instance.getId());
    }
    
    /**
     * Test of getId method, of class SessionUser.
     */
    @Test
    public void testGetId() {
        System.out.println("getId");
        SessionUser instance = new SessionUser();
        Long expResult = 1L;
        instance.setId(expResult);
        Long result = instance.getId();
        assertEquals(expResult, result);
    }

    

    /**
     * Test of getUsername method, of class SessionUser.
     */
    @Test
    public void testGetUsername() {
        System.out.println("getUsername");
        SessionUser instance = new SessionUser();
        String expResult = "juanito";
        instance.setUsername(expResult);
        String result = instance.getUsername();
        assertEquals(expResult, result);
    }

    

    /**
     * Test of getNombre method, of class SessionUser.
     */
    @Test
    public void testGetNombre() {
        System.out.println("getNombre");
        SessionUser instance = new SessionUser();
        String expResult = "Juan Lopez";
        instance.setNombre(expResult);
        String result = instance.getNombre();
        assertEquals(expResult, result);
    }

    
}
