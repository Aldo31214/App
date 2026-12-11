package com.example.todo.web;

import com.example.todo.entity.User;
import com.example.todo.service.AuthService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RegisterControllerTest {
    private static void inject(Object target, String field, Object value) throws Exception {
        var f = target.getClass().getDeclaredField(field);
        f.setAccessible(true); f.set(target, value);
    }

    @Test void registerSuccessCreatesSessionAndRedirects() throws Exception {
        AuthService auth = mock(AuthService.class);
        when(auth.register("ana", "Ana", "password1", "COMPRADOR"))
                .thenReturn(User.builder().id(4L).username("ana").nombre("Ana").rol("COMPRADOR").build());
        SessionController session = new SessionController();
        RegisterController c = new RegisterController();
        inject(c, "authService", auth); inject(c, "sessionController", session);
        c.setUsername("ana"); c.setNombre("Ana");
        c.setPassword("password1"); c.setConfirmPassword("password1");
        assertEquals("/todos?faces-redirect=true", c.register());
        assertTrue(session.isAuthenticated());
        assertEquals("COMPRADOR", session.getCurrentUser().getRol());
    }

    @Test void registerRejectsNullOrDifferentPasswords() {
        FacesContext faces = mock(FacesContext.class);
        try (MockedStatic<FacesContext> mocked = mockStatic(FacesContext.class)) {
            mocked.when(FacesContext::getCurrentInstance).thenReturn(faces);
            RegisterController c = new RegisterController();
            c.setPassword("one"); c.setConfirmPassword("two");
            assertNull(c.register());
            verify(faces).addMessage(isNull(), any(FacesMessage.class));
        }
    }

    @Test void registerHandlesBusinessValidationError() throws Exception {
        AuthService auth = mock(AuthService.class);
        when(auth.register("ana", "Ana", "password1", "COMPRADOR"))
                .thenThrow(new IllegalArgumentException("Datos inválidos"));
        FacesContext faces = mock(FacesContext.class);
        try (MockedStatic<FacesContext> mocked = mockStatic(FacesContext.class)) {
            mocked.when(FacesContext::getCurrentInstance).thenReturn(faces);
            RegisterController c = new RegisterController();
            inject(c, "authService", auth); inject(c, "sessionController", new SessionController());
            c.setUsername("ana"); c.setNombre("Ana");
            c.setPassword("password1"); c.setConfirmPassword("password1");
            assertNull(c.register());
            verify(faces).addMessage(isNull(), any(FacesMessage.class));
        }
    }

    @Test void beanPropertiesCanBeReadAndWritten() {
        RegisterController c = new RegisterController();
        c.setUsername("u"); c.setNombre("n"); c.setPassword("p"); c.setConfirmPassword("p"); c.setRol("VENDEDOR");
        assertAll(() -> assertEquals("u", c.getUsername()), () -> assertEquals("n", c.getNombre()),
                () -> assertEquals("p", c.getPassword()), () -> assertEquals("p", c.getConfirmPassword()),
                () -> assertEquals("VENDEDOR", c.getRol()));
    }
}