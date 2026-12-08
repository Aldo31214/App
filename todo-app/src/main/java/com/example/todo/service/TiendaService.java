/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.todo.service;

import com.example.todo.entity.DetallePedido;
import com.example.todo.entity.EstadoPedido;
import com.example.todo.entity.Pedido;
import com.example.todo.entity.Producto;
import com.example.todo.entity.User;
import com.example.todo.repository.ProductoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@ApplicationScoped
@Slf4j
public class TiendaService {

    @PersistenceContext(unitName = "todoPU")
    private EntityManager em;

    @Inject
    private ProductoRepository productoRepository;

    public TiendaService() {
        // Constructor requerido para la creación del proxy CDI.
    }

    public List<Producto> listarProductos() {
        return productoRepository.findAllOrdered();
    }

    public List<Producto> buscarProductos(String categoria, String texto) {
        return productoRepository.findByFilters(categoria, texto);
    }

    public List<String> listarCategorias() {
        return productoRepository.findCategories();
    }

    @Transactional
    public Producto crearProducto(
            String sku,
            String nombre,
            String categoria,
            String descripcion,
            BigDecimal precio,
            Integer stock
    ) {
        validateProducto(sku, nombre, categoria, precio, stock);

        Producto producto = Producto.builder()
                .sku(sku.trim().toUpperCase())
                .nombre(nombre.trim())
                .categoria(categoria.trim())
                .descripcion(descripcion == null ? null : descripcion.trim())
                .precio(precio)
                .stock(stock)
                .build();

        productoRepository.save(producto);
        log.info("Producto creado. id={}, sku={}", producto.getId(), producto.getSku());
        return producto;
    }

    @Transactional
    public void actualizarProducto(
            Long productoId,
            String sku,
            String nombre,
            String categoria,
            String descripcion,
            BigDecimal precio,
            Integer stock
    ) {
        if (productoId == null) {
            throw new IllegalArgumentException("Identificador de producto inválido.");
        }
        validateProducto(sku, nombre, categoria, precio, stock);

        Producto producto = productoRepository.findById(productoId);
        if (producto == null) {
            throw new IllegalArgumentException("El producto no existe.");
        }

        producto.setSku(sku.trim().toUpperCase());
        producto.setNombre(nombre.trim());
        producto.setCategoria(categoria.trim());
        producto.setDescripcion(descripcion == null ? null : descripcion.trim());
        producto.setPrecio(precio);
        producto.setStock(stock);

        productoRepository.save(producto);
        log.info("Producto actualizado. id={}, sku={}", producto.getId(), producto.getSku());
    }

    @Transactional
    public void eliminarProducto(Long productoId) {
        if (productoId == null) {
            throw new IllegalArgumentException("Identificador de producto inválido.");
        }
        Producto producto = productoRepository.findById(productoId);
        if (producto == null) {
            throw new IllegalArgumentException("El producto no existe.");
        }
        productoRepository.delete(producto);
        log.info("Producto eliminado. id={}", productoId);
    }

    /**
     * Procesa una compra a partir de un mapa {productoId -> cantidad}.
     */
    @Transactional
    public Pedido realizarPedido(User usuario, Map<Long, Integer> cantidadesPorProducto) {
        if (usuario == null || usuario.getId() == null) {
            throw new IllegalArgumentException("Usuario inválido para realizar el pedido.");
        }
        if (cantidadesPorProducto == null || cantidadesPorProducto.isEmpty()) {
            throw new IllegalArgumentException("El carrito está vacío.");
        }

        User usuarioManaged = em.find(User.class, usuario.getId());
        if (usuarioManaged == null) {
            throw new IllegalArgumentException("El usuario no existe en la base de datos.");
        }

        Pedido pedido = Pedido.builder()
                .usuario(usuarioManaged)
                .estado(EstadoPedido.PAGADO)
                .total(BigDecimal.ZERO)
                .build();

        BigDecimal totalPedido = BigDecimal.ZERO;

        for (Map.Entry<Long, Integer> entry : cantidadesPorProducto.entrySet()) {
            Long productoId = entry.getKey();
            Integer cantidad = entry.getValue();

            if (cantidad == null || cantidad <= 0) {
                continue;
            }

            Producto producto = productoRepository.findById(productoId);
            if (producto == null) {
                throw new IllegalArgumentException("Producto no encontrado: " + productoId);
            }
            if (producto.getStock() < cantidad) {
                throw new IllegalArgumentException(
                        "Stock insuficiente para '" + producto.getNombre()
                                + "'. Disponible: " + producto.getStock()
                );
            }

            // Descontar stock y guardar cambio
            producto.setStock(producto.getStock() - cantidad);
            productoRepository.save(producto);

            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(cantidad));
            totalPedido = totalPedido.add(subtotal);

            DetallePedido detalle = DetallePedido.builder()
                    .pedido(pedido)
                    .producto(producto)
                    .cantidad(cantidad)
                    .precioUnitario(producto.getPrecio())
                    .subtotal(subtotal)
                    .build();

            pedido.getDetalles().add(detalle);
        }

        if (pedido.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("No hay productos válidos en el carrito.");
        }

        pedido.setTotal(totalPedido);
        em.persist(pedido);

        log.info("Pedido registrado. pedidoId={}, usuarioId={}, total={}",
                pedido.getId(), usuarioManaged.getId(), pedido.getTotal());

        return pedido;
    }

    private void validateProducto(
            String sku,
            String nombre,
            String categoria,
            BigDecimal precio,
            Integer stock
    ) {
        if (sku == null || sku.isBlank() || sku.trim().length() > 40) {
            throw new IllegalArgumentException("El SKU es obligatorio (máximo 40 caracteres).");
        }
        if (nombre == null || nombre.isBlank() || nombre.trim().length() > 150) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio (máximo 150 caracteres).");
        }
        if (categoria == null || categoria.isBlank() || categoria.trim().length() > 80) {
            throw new IllegalArgumentException("La categoría es obligatoria (máximo 80 caracteres).");
        }
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        if (stock == null || stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
    }
}