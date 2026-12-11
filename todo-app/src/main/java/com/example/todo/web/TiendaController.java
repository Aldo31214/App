/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package com.example.todo.web;

import com.example.todo.entity.Pedido;
import com.example.todo.entity.Producto;
import com.example.todo.entity.User;
import com.example.todo.service.TiendaService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Named("tiendaController")
@SessionScoped
@Slf4j
public class TiendaController implements Serializable {

    private static final long serialVersionUID = 1L;

    @Getter
    @Setter
    public static class ItemCarrito implements Serializable {
        private static final long serialVersionUID = 1L;
        private Producto producto;
        private int cantidad;

        public ItemCarrito(Producto producto, int cantidad) {
            this.producto = producto;
            this.cantidad = cantidad;
        }

        public BigDecimal getSubtotal() {
            if (producto == null || producto.getPrecio() == null) {
                return BigDecimal.ZERO;
            }
            return producto.getPrecio().multiply(BigDecimal.valueOf(cantidad));
        }
    }

    @Inject
    private TiendaService tiendaService;

    @Inject
    private SessionController sessionController;

    @Getter
    private List<Producto> productos = new ArrayList<>();

    @Getter
    private List<String> categorias = new ArrayList<>();

    @Getter
    @Setter
    private String categoriaSeleccionada = "";

    @Getter
    @Setter
    private String busqueda = "";

    private final Map<Long, ItemCarrito> carritoMap = new LinkedHashMap<>();

    @Getter
    @Setter
    private boolean pendienteConfirmarCompra = false;

    @Getter
    @Setter
    private boolean volverATiendaTrasLogin = false;

    @Getter
    @Setter
    private String telefonoEntrega;

    @Getter
    @Setter
    private String direccionEntrega;

    @Getter
    @Setter
    private String notasEntrega;

    @Getter
    @Setter
    private String nuevoSku;

    @Getter
    @Setter
    private String nuevoNombre;

    @Getter
    @Setter
    private String nuevaCategoria;

    @Getter
    @Setter
    private String nuevaDescripcion;

    @Getter
    @Setter
    private BigDecimal nuevoPrecio;

    @Getter
    @Setter
    private Integer nuevoStock;

    @Getter
    private Long editandoId;

    @Getter
    @Setter
    private String skuEdicion;

    @Getter
    @Setter
    private String nombreEdicion;

    @Getter
    @Setter
    private String categoriaEdicion;

    @Getter
    @Setter
    private String descripcionEdicion;

    @Getter
    @Setter
    private BigDecimal precioEdicion;

    @Getter
    @Setter
    private Integer stockEdicion;

    public TiendaController() {
        // Constructor requerido por CDI.
    }

    @PostConstruct
    public void init() {
        refrescarCatalogo();
    }

    public boolean isUsuarioAutenticado() {
        return sessionController != null && sessionController.getCurrentUser() != null;
    }

    public String irALoginDesdeTienda() {
        this.volverATiendaTrasLogin = true;
        return "/login.xhtml?faces-redirect=true";
    }

    public String irARegistroDesdeTienda() {
        this.volverATiendaTrasLogin = true;
        return "/register.xhtml?faces-redirect=true";
    }

    public String consumirDestinoPostLogin() {
        boolean regresar = this.volverATiendaTrasLogin || (this.pendienteConfirmarCompra && !carritoMap.isEmpty());
        this.volverATiendaTrasLogin = false;
        this.pendienteConfirmarCompra = false;
        if (regresar) {
            return "/tienda.xhtml?faces-redirect=true";
        }
        return null;
    }

    public void refrescarCatalogo() {
        if (tiendaService == null) {
            return;
        }
        categorias = tiendaService.listarCategorias();
        productos = tiendaService.buscarProductos(categoriaSeleccionada, busqueda);
    }

    public void filtrar() {
        refrescarCatalogo();
    }

    public void limpiarFiltros() {
        categoriaSeleccionada = "";
        busqueda = "";
        refrescarCatalogo();
    }

    public List<ItemCarrito> getCarrito() {
        return new ArrayList<>(carritoMap.values());
    }

    public BigDecimal getTotalCarrito() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemCarrito item : carritoMap.values()) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }

    public void agregarAlCarrito(Producto producto) {
        if (producto == null || producto.getId() == null) {
            return;
        }
        ItemCarrito actual = carritoMap.get(producto.getId());
        int cantidadDeseada = (actual == null ? 0 : actual.getCantidad()) + 1;

        if (producto.getStock() == null || cantidadDeseada > producto.getStock()) {
            addError("No hay suficiente stock disponible para " + producto.getNombre() + ".");
            return;
        }

        if (actual == null) {
            carritoMap.put(producto.getId(), new ItemCarrito(producto, 1));
        } else {
            actual.setCantidad(cantidadDeseada);
        }
        addInfo("Agregado al carrito: " + producto.getNombre());
    }

    public void quitarDelCarrito(ItemCarrito item) {
        if (item == null || item.getProducto() == null || item.getProducto().getId() == null) {
            return;
        }
        carritoMap.remove(item.getProducto().getId());
    }

    public String comprar() {
        if (carritoMap.isEmpty()) {
            addError("El carrito está vacío.");
            return null;
        }
        if (!isUsuarioAutenticado()) {
            this.pendienteConfirmarCompra = true;
            addError("Inicia sesión o regístrate para confirmar tu compra. Tu carrito se conserva.");
            return "/login.xhtml?faces-redirect=true";
        }

        Map<Long, Integer> cantidades = new LinkedHashMap<>();
        for (Map.Entry<Long, ItemCarrito> entry : carritoMap.entrySet()) {
            cantidades.put(entry.getKey(), entry.getValue().getCantidad());
        }

        try {
            SessionUser current = sessionController.getCurrentUser();
            User usuarioRef = new User();
            usuarioRef.setId(current.getId());

            Pedido pedido = tiendaService.realizarPedido(usuarioRef, cantidades);
            carritoMap.clear();
            this.pendienteConfirmarCompra = false;
            this.volverATiendaTrasLogin = false;
            this.telefonoEntrega = null;
            this.direccionEntrega = null;
            this.notasEntrega = null;
            refrescarCatalogo();
            addInfo("Compra registrada con éxito. Folio #" + pedido.getId());
        } catch (IllegalArgumentException ex) {
            log.warn("Error al procesar pedido: {}", ex.getMessage());
            addError(ex.getMessage());
        }
        return null;
    }

    public void crearProducto() {
        try {
            tiendaService.crearProducto(
                    nuevoSku,
                    nuevoNombre,
                    nuevaCategoria,
                    nuevaDescripcion,
                    nuevoPrecio,
                    nuevoStock
            );
            nuevoSku = null;
            nuevoNombre = null;
            nuevaCategoria = null;
            nuevaDescripcion = null;
            nuevoPrecio = null;
            nuevoStock = null;
            refrescarCatalogo();
            addInfo("Producto guardado en el catálogo.");
        } catch (IllegalArgumentException ex) {
            log.warn("Error al crear producto: {}", ex.getMessage());
            addError(ex.getMessage());
        }
    }

    public void iniciarEdicion(Producto producto) {
        if (producto == null) {
            return;
        }
        this.editandoId = producto.getId();
        this.skuEdicion = producto.getSku();
        this.nombreEdicion = producto.getNombre();
        this.categoriaEdicion = producto.getCategoria();
        this.descripcionEdicion = producto.getDescripcion();
        this.precioEdicion = producto.getPrecio();
        this.stockEdicion = producto.getStock();
    }

    public void guardarEdicion() {
        if (editandoId == null) {
            return;
        }
        try {
            tiendaService.actualizarProducto(
                    editandoId,
                    skuEdicion,
                    nombreEdicion,
                    categoriaEdicion,
                    descripcionEdicion,
                    precioEdicion,
                    stockEdicion
            );
            cancelarEdicion();
            refrescarCatalogo();
            addInfo("Producto actualizado.");
        } catch (IllegalArgumentException ex) {
            log.warn("Error al actualizar producto: {}", ex.getMessage());
            addError(ex.getMessage());
        }
    }

    public void cancelarEdicion() {
        this.editandoId = null;
        this.skuEdicion = null;
        this.nombreEdicion = null;
        this.categoriaEdicion = null;
        this.descripcionEdicion = null;
        this.precioEdicion = null;
        this.stockEdicion = null;
    }

    public void eliminarProducto(Producto producto) {
        if (producto == null || producto.getId() == null) {
            return;
        }
        try {
            tiendaService.eliminarProducto(producto.getId());
            carritoMap.remove(producto.getId());
            refrescarCatalogo();
            addInfo("Producto eliminado.");
        } catch (IllegalArgumentException ex) {
            log.warn("Error al eliminar producto: {}", ex.getMessage());
            addError(ex.getMessage());
        }
    }

    private void addInfo(String mensaje) {
        FacesContext ctx = FacesContext.getCurrentInstance();
        if (ctx != null) {
            ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, mensaje, null));
        }
    }

    private void addError(String mensaje) {
        FacesContext ctx = FacesContext.getCurrentInstance();
        if (ctx != null) {
            ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, mensaje, null));
        }
    }
}