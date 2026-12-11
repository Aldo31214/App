/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.todo.rest;

import com.example.todo.entity.Producto;
import com.example.todo.service.TiendaService;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.RuntimeDelegate;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoResourceTest {

    @Mock
    private TiendaService tiendaService;

    @InjectMocks
    private ProductoResource resource;

    @BeforeAll
    static void initRuntimeDelegate() {
        RuntimeDelegate delegate = mock(RuntimeDelegate.class);
        lenient().when(delegate.createResponseBuilder()).thenAnswer(inv -> {
            Response.ResponseBuilder builder = mock(
                    Response.ResponseBuilder.class,
                    withSettings().defaultAnswer(RETURNS_SELF)
            );
            int[] statusHolder = new int[]{200};
            Object[] entityHolder = new Object[1];

            lenient().doAnswer(sInv -> {
                Object arg = sInv.getArgument(0);
                if (arg instanceof Integer code) {
                    statusHolder[0] = code;
                } else if (arg instanceof Response.StatusType statusType) {
                    statusHolder[0] = statusType.getStatusCode();
                }
                return builder;
            }).when(builder).status(anyInt());

            lenient().doAnswer(sInv -> {
                Object arg = sInv.getArgument(0);
                if (arg instanceof Response.StatusType statusType) {
                    statusHolder[0] = statusType.getStatusCode();
                }
                return builder;
            }).when(builder).status(any(Response.StatusType.class));

            lenient().doAnswer(eInv -> {
                entityHolder[0] = eInv.getArgument(0);
                return builder;
            }).when(builder).entity(any());

            lenient().doAnswer(bInv -> {
                Response resp = mock(Response.class);
                lenient().when(resp.getStatus()).thenReturn(statusHolder[0]);
                lenient().when(resp.getEntity()).thenReturn(entityHolder[0]);
                return resp;
            }).when(builder).build();

            return builder;
        });
        RuntimeDelegate.setInstance(delegate);
    }

    @Test
    void listarSinFiltrosLlamaListarProductosYConFiltrosLlamaBuscarProductos() {
        Producto p1 = Producto.builder().id(1L).sku("SKU-1").nombre("Sensor").categoria("Sensores")
                .precio(BigDecimal.TEN).stock(5).build();
        when(tiendaService.listarProductos()).thenReturn(List.of(p1));
        when(tiendaService.buscarProductos("Sensores", "DHT")).thenReturn(List.of(p1));

        assertEquals(1, resource.listar(null, "  ").size());
        assertEquals(1, resource.listar("Sensores", "DHT").size());
        verify(tiendaService).listarProductos();
        verify(tiendaService).buscarProductos("Sensores", "DHT");
    }

    @Test
    void crearRetornaCreatedOBadRequest() {
        Producto entrada = Producto.builder().sku("esp-01").nombre("ESP32").categoria("MCU")
                .descripcion("Placa").precio(new BigDecimal("200.00")).stock(4).build();
        Producto creado = Producto.builder().id(10L).sku("ESP-01").nombre("ESP32").categoria("MCU")
                .descripcion("Placa").precio(new BigDecimal("200.00")).stock(4).build();

        when(tiendaService.crearProducto(any(), any(), any(), any(), any(), any())).thenReturn(creado);

        Response okResp = resource.crear(entrada);
        assertEquals(Response.Status.CREATED.getStatusCode(), okResp.getStatus());
        assertEquals(creado, okResp.getEntity());

        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), resource.crear(null).getStatus());

        when(tiendaService.crearProducto(any(), any(), any(), any(), any(), any()))
                .thenThrow(new IllegalArgumentException("SKU inválido"));
        Response errResp = resource.crear(entrada);
        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), errResp.getStatus());
    }

    @Test
    void actualizarRetornaOkOBadRequest() {
        Producto entrada = Producto.builder().sku("sku-2").nombre("Multímetro").categoria("Lab")
                .descripcion("Digital").precio(new BigDecimal("500.00")).stock(3).build();

        Response okResp = resource.actualizar(2L, entrada);
        assertEquals(Response.Status.OK.getStatusCode(), okResp.getStatus());
        verify(tiendaService).actualizarProducto(eq(2L), eq("sku-2"), eq("Multímetro"),
                eq("Lab"), eq("Digital"), eq(new BigDecimal("500.00")), eq(3));

        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), resource.actualizar(2L, null).getStatus());

        doThrow(new IllegalArgumentException("No existe")).when(tiendaService)
                .actualizarProducto(any(), any(), any(), any(), any(), any(), any());
        Response errResp = resource.actualizar(99L, entrada);
        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), errResp.getStatus());
    }

    @Test
    void eliminarRetornaNoContentONotFound() {
        Response okResp = resource.eliminar(1L);
        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), okResp.getStatus());
        verify(tiendaService).eliminarProducto(1L);

        doThrow(new IllegalArgumentException("No encontrado")).when(tiendaService).eliminarProducto(99L);
        Response notFoundResp = resource.eliminar(99L);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), notFoundResp.getStatus());
    }
}