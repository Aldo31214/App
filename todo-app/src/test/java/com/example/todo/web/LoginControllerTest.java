package com.example.todo.web;

import com.example.todo.entity.User;
import com.example.todo.service.AuthService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LoginControllerTest {
    private static void inject(Object target, String field, Object value) throws Exception {
        var f = target.getClass().getDeclaredField(field);
        f.setAccessible(true);
        f.set(target, value);
    }

    @Test void loginSuccessCreatesSessionAndRedirects() throws Exception {
        AuthService auth = mock(AuthService.class);
        SessionController session = new SessionController();
        User user = User.builder().id(7L).username("ana").nombre("Ana").build();
        when(auth.authenticate("ana", "pass")).thenReturn(Optional.of(user));
        LoginController controller = new LoginController();
        inject(controller, "authService", auth);
        inject(controller, "sessionController", session);
        controller.setUsername("ana");
        controller.setPassword("pass");

        assertEquals("/todos?faces-redirect=true", controller.login());
        assertTrue(session.isAuthenticated());
        assertEquals("ana", session.getCurrentUser().getUsername());
    }

    @Test void loginFailureAddsFacesMessage() throws Exception {
        AuthService auth = mock(AuthService.class);
        when(auth.authenticate("ana", "bad")).thenReturn(Optional.empty());
        FacesContext faces = mock(FacesContext.class);
        try (MockedStatic<FacesContext> mocked = mockStatic(FacesContext.class)) {
            mocked.when(FacesContext::getCurrentInstance).thenReturn(faces);
            LoginController controller = new LoginController();
            inject(controller, "authService", auth);
            inject(controller, "sessionController", new SessionController());
            controller.setUsername("ana");
            controller.setPassword("bad");
            assertNull(controller.login());
            verify(faces).addMessage(isNull(), any(FacesMessage.class));
        }
    }

    @Test void beanPropertiesCanBeReadAndWritten() {
        LoginController c = new LoginController();
        c.setUsername("u"); c.setPassword("p");
        assertEquals("u", c.getUsername());
        assertEquals("p", c.getPassword());
    }
}
