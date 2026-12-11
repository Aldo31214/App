/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.todo.service;

import com.example.todo.entity.EstadoPedido;
import com.example.todo.entity.Pedido;
import com.example.todo.entity.Producto;
import com.example.todo.entity.User;
import com.example.todo.repository.ProductoRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TiendaServiceTest {

    @Mock
    private EntityManager em;

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private TiendaService service;

    @BeforeEach
    void injectEntityManager() throws Exception {
        Field emField = TiendaService.class.getDeclaredField("em");
        emField.setAccessible(true);
        emField.set(service, em);
    }

    @Test
    void listarBuscarYCategoriasDeleganEnRepositorio() {
        when(productoRepository.findAllOrdered()).thenReturn(List.of());
        when(productoRepository.findByFilters("Sensores", "DHT")).thenReturn(List.of());
        when(productoRepository.findCategories()).thenReturn(List.of("Sensores"));

        assertTrue(service.listarProductos().isEmpty());
        assertTrue(service.buscarProductos("Sensores", "DHT").isEmpty());
        assertEquals(List.of("Sensores"), service.listarCategorias());
    }

    @Test
    void crearProductoNormalizaSkuYGuarda() {
        when(productoRepository.save(any(Producto.class))).thenAnswer(inv -> {
            Producto p = inv.getArgument(0);
            p.setId(1L);
            return p;
        });

        Producto creado = service.crearProducto(
                " esp-32 ",
                " ESP32 DevKit ",
                " Microcontroladores ",
                " WiFi + BT ",
                new BigDecimal("250.00"),
                10
        );

        assertEquals("ESP-32", creado.getSku());
        assertEquals("ESP32 DevKit", creado.getNombre());
        assertEquals("Microcontroladores", creado.getCategoria());
        assertEquals("WiFi + BT", creado.getDescripcion());
        assertEquals(new BigDecimal("250.00"), creado.getPrecio());
        assertEquals(10, creado.getStock());
        verify(productoRepository).save(any(Producto.class));
    }

    @Test
    void crearProductoRechazaValoresInvalidos() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.crearProducto("", "Prod", "Cat", null, BigDecimal.TEN, 5)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.crearProducto("SKU-1", " ", "Cat", null, BigDecimal.TEN, 5)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.crearProducto("SKU-1", "Prod", "", null, BigDecimal.TEN, 5)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.crearProducto("SKU-1", "Prod", "Cat", null, BigDecimal.ZERO, 5)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.crearProducto("SKU-1", "Prod", "Cat", null, new BigDecimal("-1"), 5)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.crearProducto("SKU-1", "Prod", "Cat", null, BigDecimal.TEN, -1))
        );
        verifyNoInteractions(productoRepository);
    }

    @Test
    void actualizarYEliminarProductoValidanExistencia() {
        Producto existente = Producto.builder()
                .id(5L)
                .sku("OLD")
                .nombre("Viejo")
                .categoria("Cat")
                .precio(BigDecimal.TEN)
                .stock(4)
                .build();

        when(productoRepository.findById(5L)).thenReturn(existente);
        when(productoRepository.save(any(Producto.class))).thenAnswer(inv -> inv.getArgument(0));

        service.actualizarProducto(5L, "new-1", "Nuevo", "Cat2", null, new BigDecimal("99.50"), 8);
        assertEquals("NEW-1", existente.getSku());
        assertEquals(8, existente.getStock());

        service.eliminarProducto(5L);
        verify(productoRepository).delete(existente);

        when(productoRepository.findById(99L)).thenReturn(null);
        assertThrows(IllegalArgumentException.class, () -> service.eliminarProducto(99L));
        assertThrows(IllegalArgumentException.class, () -> service.eliminarProducto(null));
        assertThrows(IllegalArgumentException.class, () -> service.actualizarProducto(
                null, "A", "B", "C", null, BigDecimal.ONE, 1));
        assertThrows(IllegalArgumentException.class, () -> service.actualizarProducto(
                99L, "A", "B", "C", null, BigDecimal.ONE, 1));
    }

    @Test
    void realizarPedidoDescuentaStockYCalculaTotal() {
        User user = User.builder().id(2L).username("aldo").nombre("Aldo").rol("COMPRADOR").build();
        Producto prod = Producto.builder()
                .id(10L)
                .sku("SEN-01")
                .nombre("Sensor")
                .categoria("Sensores")
                .precio(new BigDecimal("120.00"))
                .stock(5)
                .build();

        when(em.find(User.class, 2L)).thenReturn(user);
        when(productoRepository.findById(10L)).thenReturn(prod);
        when(productoRepository.save(any(Producto.class))).thenAnswer(inv -> inv.getArgument(0));

        Map<Long, Integer> carrito = new LinkedHashMap<>();
        carrito.put(10L, 2);
        carrito.put(11L, 0);

        Pedido pedido = service.realizarPedido(user, carrito);

        assertEquals(EstadoPedido.PAGADO, pedido.getEstado());
        assertEquals(new BigDecimal("240.00"), pedido.getTotal());
        assertEquals(3, prod.getStock());
        assertEquals(1, pedido.getDetalles().size());
        verify(em).persist(pedido);
    }

    @Test
    void realizarPedidoRechazaStockInsuficienteYEntradasInvalidas() {
        User user = User.builder().id(2L).build();
        Producto prod = Producto.builder()
                .id(10L)
                .nombre("Sensor")
                .precio(BigDecimal.TEN)
                .stock(1)
                .build();

        assertThrows(IllegalArgumentException.class, () -> service.realizarPedido(null, Map.of(10L, 1)));
        assertThrows(IllegalArgumentException.class, () -> service.realizarPedido(user, Map.of()));

        when(em.find(User.class, 2L)).thenReturn(null);
        assertThrows(IllegalArgumentException.class, () -> service.realizarPedido(user, Map.of(10L, 1)));

        when(em.find(User.class, 2L)).thenReturn(user);
        when(productoRepository.findById(10L)).thenReturn(prod);
        assertThrows(IllegalArgumentException.class, () -> service.realizarPedido(user, Map.of(10L, 3)));
    }
}