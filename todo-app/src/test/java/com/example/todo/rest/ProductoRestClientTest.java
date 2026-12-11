/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.todo.rest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoRestClientTest {

    @Mock
    private HttpClient httpClient;

    @Mock
    private HttpResponse<String> httpResponse;

    @Test
    void constructorPorDefectoFunciona() {
        ProductoRestClient defaultClient = new ProductoRestClient();
        assertNotNull(defaultClient);
    }

    @Test
    @SuppressWarnings("unchecked")
    void obtenerProductosJsonRetornaCuerpoEnRespuesta200() throws Exception {
        when(httpResponse.statusCode()).thenReturn(200);
        when(httpResponse.body()).thenReturn("[{\"id\":1,\"nombre\":\"ESP32\"}]");
        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenReturn(httpResponse);

        ProductoRestClient client = new ProductoRestClient(httpClient);
        String json = client.obtenerProductosJson("http://localhost:8080/todo-app/");

        assertEquals("[{\"id\":1,\"nombre\":\"ESP32\"}]", json);
    }

    @Test
    @SuppressWarnings("unchecked")
    void obtenerProductosJsonLanzaExcepcionEnErrorHttpORedOInterrupcion() throws Exception {
        ProductoRestClient client = new ProductoRestClient(httpClient);

        assertThrows(IllegalArgumentException.class, () -> client.obtenerProductosJson(" "));

        when(httpResponse.statusCode()).thenReturn(500);
        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenReturn(httpResponse);
        assertThrows(IllegalStateException.class,
                () -> client.obtenerProductosJson("http://localhost:8080/todo-app"));

        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenThrow(new IOException("Fallo red"));
        assertThrows(IllegalStateException.class,
                () -> client.obtenerProductosJson("http://localhost:8080/todo-app"));

        when(httpClient.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
                .thenThrow(new InterruptedException("Interrumpido"));
        assertThrows(IllegalStateException.class,
                () -> client.obtenerProductosJson("http://localhost:8080/todo-app"));
        assertTrue(Thread.currentThread().isInterrupted());
        Thread.interrupted(); // limpia flag para no afectar otras pruebas
    }
}