package com.example.todo.web;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.Locale;
import java.util.Map;

/** Keeps the selected UI language for the lifetime of the user's HTTP session. */
@Named
@SessionScoped
public class LocaleController implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Map<String, Locale> SUPPORTED = Map.of(
            "es", Locale.forLanguageTag("es"),
            "en", Locale.forLanguageTag("en"),
            "fr", Locale.forLanguageTag("fr")
    );

    private String language = "es";

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        if (language != null && SUPPORTED.containsKey(language)) {
            this.language = language;
        }
    }

    public Locale getLocale() {
        return SUPPORTED.getOrDefault(language, Locale.forLanguageTag("es"));
    }

    /** Applies the selected locale and reloads the current view. */
    public String changeLanguage() {
        FacesContext context = FacesContext.getCurrentInstance();
        if (context != null && context.getViewRoot() != null) {
            context.getViewRoot().setLocale(getLocale());
            String viewId = context.getViewRoot().getViewId();
            if (viewId != null) {
                return viewId + "?faces-redirect=true";
            }
        }
        return null;
    }
}