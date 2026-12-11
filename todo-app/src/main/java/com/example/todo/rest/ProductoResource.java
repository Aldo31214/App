/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.todo.rest;

import com.example.todo.entity.Producto;
import com.example.todo.service.TiendaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/productos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductoResource {

    @Inject
    private TiendaService tiendaService;

    @GET
    public List<Producto> listar(@QueryParam("categoria") String categoria,
                                 @QueryParam("q") String texto) {
        if ((categoria == null || categoria.isBlank()) && (texto == null || texto.isBlank())) {
            return tiendaService.listarProductos();
        }
        return tiendaService.buscarProductos(categoria, texto);
    }

    @POST
    public Response crear(Producto producto) {
        if (producto == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("El cuerpo del producto es obligatorio.")
                    .type(MediaType.TEXT_PLAIN)
                    .build();
        }
        try {
            Producto creado = tiendaService.crearProducto(
                    producto.getSku(),
                    producto.getNombre(),
                    producto.getCategoria(),
                    producto.getDescripcion(),
                    producto.getPrecio(),
                    producto.getStock()
            );
            return Response.status(Response.Status.CREATED).entity(creado).build();
        } catch (IllegalArgumentException ex) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(ex.getMessage())
                    .type(MediaType.TEXT_PLAIN)
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Long id, Producto producto) {
        if (producto == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("El cuerpo del producto es obligatorio.")
                    .type(MediaType.TEXT_PLAIN)
                    .build();
        }
        try {
            tiendaService.actualizarProducto(
                    id,
                    producto.getSku(),
                    producto.getNombre(),
                    producto.getCategoria(),
                    producto.getDescripcion(),
                    producto.getPrecio(),
                    producto.getStock()
            );
            return Response.ok().build();
        } catch (IllegalArgumentException ex) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(ex.getMessage())
                    .type(MediaType.TEXT_PLAIN)
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        try {
            tiendaService.eliminarProducto(id);
            return Response.noContent().build();
        } catch (IllegalArgumentException ex) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(ex.getMessage())
                    .type(MediaType.TEXT_PLAIN)
                    .build();
        }
    }
}