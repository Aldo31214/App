package com.example.todo.web;

import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SessionControllerTest {
    @Test void startsUnauthenticatedAndRequiresLogin() throws Exception {
        SessionController controller = new SessionController();
        assertFalse(controller.isAuthenticated());
        assertNull(controller.getCurrentUser());
        assertEquals("/login?faces-redirect=true", controller.requireLogin());
    }

    @Test void loginAuthenticatesAndRequireLoginAllowsAccess() throws Exception {
        SessionController controller = new SessionController();
        SessionUser user = new SessionUser(1L, "ana", "Ana");
        controller.login(user);
        assertTrue(controller.isAuthenticated());
        assertSame(user, controller.getCurrentUser());
        assertNull(controller.requireLogin());
    }

    @Test void logoutInvalidatesSessionAndClearsUser() {
        FacesContext faces = mock(FacesContext.class);
        ExternalContext external = mock(ExternalContext.class);
        when(faces.getExternalContext()).thenReturn(external);
        try (MockedStatic<FacesContext> mocked = mockStatic(FacesContext.class)) {
            mocked.when(FacesContext::getCurrentInstance).thenReturn(faces);
            SessionController controller = new SessionController();
            controller.login(new SessionUser(1L, "ana", "Ana"));
            assertEquals("/login?faces-redirect=true", controller.logout());
            assertFalse(controller.isAuthenticated());
            assertNull(controller.getCurrentUser());
            verify(external).invalidateSession();
        }
    }

    @Test void logoutWithoutUserAlsoInvalidatesSession() {
        FacesContext faces = mock(FacesContext.class);
        ExternalContext external = mock(ExternalContext.class);
        when(faces.getExternalContext()).thenReturn(external);
        try (MockedStatic<FacesContext> mocked = mockStatic(FacesContext.class)) {
            mocked.when(FacesContext::getCurrentInstance).thenReturn(faces);
            SessionController controller = new SessionController();
            assertEquals("/login?faces-redirect=true", controller.logout());
            verify(external).invalidateSession();
        }
    }
}
