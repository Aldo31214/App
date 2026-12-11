/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.todo.web;

import com.example.todo.entity.Pedido;
import com.example.todo.entity.Producto;
import com.example.todo.entity.User;
import com.example.todo.service.TiendaService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class TiendaControllerTest {
    private static void inject(Object target, String field, Object value) throws Exception {
        var f = target.getClass().getDeclaredField(field);
        f.setAccessible(true);
        f.set(target, value);
    }

    private Producto prod(Long id, String sku, String nombre, String precio, int stock) {
        return Producto.builder()
                .id(id).sku(sku).nombre(nombre).categoria("Sensores")
                .descripcion("Desc").precio(new BigDecimal(precio)).stock(stock).build();
    }

    @Test
    void catalogoFiltrosYNavegacionFuncionan() throws Exception {
        TiendaService svc = mock(TiendaService.class);
        SessionController session = new SessionController();
        when(svc.listarCategorias()).thenReturn(List.of("Sensores"));
        when(svc.buscarProductos(any(), any())).thenReturn(List.of());

        TiendaController c = new TiendaController();
        assertDoesNotThrow(c::refrescarCatalogo);
        inject(c, "tiendaService", svc);
        inject(c, "sessionController", session);

        c.init();
        assertEquals(List.of("Sensores"), c.getCategorias());
        c.setCategoriaSeleccionada("Sensores");
        c.setBusqueda("DHT");
        c.filtrar();
        c.limpiarFiltros();
        assertEquals("", c.getCategoriaSeleccionada());
        assertEquals("", c.getBusqueda());

        assertFalse(c.isUsuarioAutenticado());
        assertNull(c.consumirDestinoPostLogin());
        assertEquals("/login.xhtml?faces-redirect=true", c.irALoginDesdeTienda());
        assertEquals("/tienda.xhtml?faces-redirect=true", c.consumirDestinoPostLogin());
        assertEquals("/register.xhtml?faces-redirect=true", c.irARegistroDesdeTienda());
        assertEquals("/tienda.xhtml?faces-redirect=true", c.consumirDestinoPostLogin());
    }

    @Test
    void carritoSubtotalYComprarCubrenFlujosYMensajes() throws Exception {
        TiendaService svc = mock(TiendaService.class);
        SessionController session = new SessionController();
        TiendaController c = new TiendaController();
        inject(c, "tiendaService", svc);
        inject(c, "sessionController", session);

        FacesContext faces = mock(FacesContext.class);
        try (MockedStatic<FacesContext> mocked = mockStatic(FacesContext.class)) {
            mocked.when(FacesContext::getCurrentInstance).thenReturn(faces);

            // Carrito vacío
            assertNull(c.comprar());
            verify(faces, atLeastOnce()).addMessage(isNull(), any(FacesMessage.class));

            // Nulos, sin stock y límite de stock
            Producto p = prod(1L, "S-1", "DHT22", "100.00", 1);
            c.agregarAlCarrito(null);
            c.agregarAlCarrito(Producto.builder().nombre("SinId").build());
            c.agregarAlCarrito(prod(2L, "S-2", "Agotado", "50.00", 0));
            c.agregarAlCarrito(p);
            c.agregarAlCarrito(p); // excede stock=1
            assertEquals(1, c.getCarrito().size());
            assertEquals(new BigDecimal("100.00"), c.getCarrito().get(0).getSubtotal());
            assertEquals(new BigDecimal("100.00"), c.getTotalCarrito());
            assertEquals(BigDecimal.ZERO, new TiendaController.ItemCarrito(null, 2).getSubtotal());

            // Sin sesión redirige a login
            assertEquals("/login.xhtml?faces-redirect=true", c.comprar());
            assertTrue(c.isPendienteConfirmarCompra());

            // Con sesión y error de negocio
            inject(session, "currentUser", new SessionUser(7L, "ana", "Ana", "COMPRADOR"));
            when(svc.realizarPedido(any(User.class), anyMap()))
                    .thenThrow(new IllegalArgumentException("Sin stock"));
            assertNull(c.comprar());

            // Con sesión y compra exitosa
            Pedido pedido = new Pedido();
            pedido.setId(99L);
            when(svc.realizarPedido(any(User.class), anyMap())).thenReturn(pedido);
            when(svc.listarCategorias()).thenReturn(List.of());
            when(svc.buscarProductos(any(), any())).thenReturn(List.of());
            c.setTelefonoEntrega("7221112233");
            c.setDireccionEntrega("Calle 1");
            c.setNotasEntrega("Nota");
            assertNull(c.comprar());
            assertTrue(c.getCarrito().isEmpty());
            assertNull(c.getTelefonoEntrega());
            verify(svc, times(2)).realizarPedido(argThat(u -> u.getId().equals(7L)), eq(Map.of(1L, 1)));

            // Quitar del carrito
            c.agregarAlCarrito(p);
            c.quitarDelCarrito(null);
            c.quitarDelCarrito(new TiendaController.ItemCarrito(null, 1));
            c.quitarDelCarrito(c.getCarrito().get(0));
            assertTrue(c.getCarrito().isEmpty());
        }
    }

    @Test
    void crudProductoYPropiedadesFuncionan() throws Exception {
        TiendaService svc = mock(TiendaService.class);
        when(svc.listarCategorias()).thenReturn(List.of());
        when(svc.buscarProductos(any(), any())).thenReturn(List.of());
        TiendaController c = new TiendaController();
        inject(c, "tiendaService", svc);

        FacesContext faces = mock(FacesContext.class);
        try (MockedStatic<FacesContext> mocked = mockStatic(FacesContext.class)) {
            mocked.when(FacesContext::getCurrentInstance).thenReturn(faces);

            // Crear ok y error
            c.setNuevoSku("SKU-9");
            c.setNuevoNombre("Relay");
            c.setNuevaCategoria("Actuadores");
            c.setNuevaDescripcion("5V");
            c.setNuevoPrecio(new BigDecimal("25.00"));
            c.setNuevoStock(4);
            c.crearProducto();
            assertNull(c.getNuevoSku());
            verify(svc).crearProducto("SKU-9", "Relay", "Actuadores", "5V", new BigDecimal("25.00"), 4);

            doThrow(new IllegalArgumentException("Dup"))
                    .when(svc).crearProducto(any(), any(), any(), any(), any(), any());
            c.crearProducto();

            // Edición: guardar sin id, iniciar null, iniciar, cancelar, guardar ok y error
            c.guardarEdicion();
            c.iniciarEdicion(null);
            Producto p = prod(3L, "E-3", "OLED", "80.00", 5);
            c.iniciarEdicion(p);
            assertEquals(3L, c.getEditandoId());
            c.cancelarEdicion();
            assertNull(c.getEditandoId());

            c.iniciarEdicion(p);
            c.setNombreEdicion("OLED Pro");
            doNothing().when(svc).actualizarProducto(any(), any(), any(), any(), any(), any(), any());
            c.guardarEdicion();
            assertNull(c.getEditandoId());

            c.iniciarEdicion(p);
            doThrow(new IllegalArgumentException("Err"))
                    .when(svc).actualizarProducto(any(), any(), any(), any(), any(), any(), any());
            c.guardarEdicion();

            // Eliminar: null, error y éxito (limpia carrito)
            c.eliminarProducto(null);
            c.eliminarProducto(Producto.builder().build());
            doThrow(new IllegalArgumentException("Uso")).when(svc).eliminarProducto(3L);
            c.eliminarProducto(p);

            reset(svc);
            when(svc.listarCategorias()).thenReturn(List.of());
            when(svc.buscarProductos(any(), any())).thenReturn(List.of());
            c.agregarAlCarrito(p);
            c.eliminarProducto(p);
            assertTrue(c.getCarrito().isEmpty());
        }
    }
}