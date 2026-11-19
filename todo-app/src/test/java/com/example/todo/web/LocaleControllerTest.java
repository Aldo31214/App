package com.example.todo.web;

import jakarta.faces.context.FacesContext;
import jakarta.faces.component.UIViewRoot;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LocaleControllerTest {

    @Test
    void defaultsToSpanish() {
        LocaleController controller = new LocaleController();

        assertEquals("es", controller.getLanguage());
        assertEquals(Locale.forLanguageTag("es"), controller.getLocale());
    }

    @Test
    void acceptsSupportedLanguages() {
        LocaleController controller = new LocaleController();

        controller.setLanguage("en");
        assertEquals("en", controller.getLanguage());
        assertEquals(Locale.ENGLISH, controller.getLocale());

        controller.setLanguage("fr");
        assertEquals("fr", controller.getLanguage());
        assertEquals(Locale.FRENCH, controller.getLocale());
    }

    @Test
    void ignoresNullAndUnsupportedLanguages() {
        LocaleController controller = new LocaleController();

        controller.setLanguage("en");
        controller.setLanguage(null);
        assertEquals("en", controller.getLanguage());
        controller.setLanguage("de");
        assertEquals("en", controller.getLanguage());
    }

    @Test
    void changeLanguageUpdatesViewLocaleAndRedirectsToCurrentView() {
        LocaleController controller = new LocaleController();
        controller.setLanguage("fr");
        FacesContext facesContext = mock(FacesContext.class);
        UIViewRoot viewRoot = mock(UIViewRoot.class);
        when(facesContext.getViewRoot()).thenReturn(viewRoot);
        when(viewRoot.getViewId()).thenReturn("/todos.xhtml");

        try (MockedStatic<FacesContext> mockedFacesContext = mockStatic(FacesContext.class)) {
            mockedFacesContext.when(FacesContext::getCurrentInstance).thenReturn(facesContext);

            String outcome = controller.changeLanguage();

            assertEquals("/todos.xhtml?faces-redirect=true", outcome);
            verify(viewRoot).setLocale(Locale.FRENCH);
        }
    }
}
