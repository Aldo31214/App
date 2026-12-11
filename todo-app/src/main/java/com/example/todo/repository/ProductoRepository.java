/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.todo.repository;

import com.example.todo.entity.Producto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;


@ApplicationScoped
public class ProductoRepository {

    @PersistenceContext(unitName = "todoPU")
    private EntityManager em;

    public List<Producto> findAllOrdered() {
        return em.createQuery(
                "select p from Producto p order by p.fechaCreacion desc",
                Producto.class
        ).getResultList();
    }

    public List<Producto> findByFilters(String categoria, String texto) {
        StringBuilder jpql = new StringBuilder("select p from Producto p where 1=1");
        boolean hasCat = categoria != null && !categoria.isBlank();
        boolean hasText = texto != null && !texto.isBlank();

        if (hasCat) {
            jpql.append(" and lower(p.categoria) = lower(:categoria)");
        }
        if (hasText) {
            jpql.append(" and (lower(p.nombre) like lower(:texto) or lower(p.sku) like lower(:texto))");
        }
        jpql.append(" order by p.nombre asc");

        var query = em.createQuery(jpql.toString(), Producto.class);
        if (hasCat) {
            query.setParameter("categoria", categoria.trim());
        }
        if (hasText) {
            query.setParameter("texto", "%" + texto.trim() + "%");
        }
        return query.getResultList();
    }

    public List<String> findCategories() {
        return em.createQuery(
                "select distinct p.categoria from Producto p order by p.categoria asc",
                String.class
        ).getResultList();
    }

    public Producto findById(Long id) {
        return id == null ? null : em.find(Producto.class, id);
    }

    public Producto save(Producto producto) {
        if (producto.getId() == null) {
            em.persist(producto);
            return producto;
        }
        return em.merge(producto);
    }

    public void delete(Producto producto) {
        em.remove(em.contains(producto) ? producto : em.merge(producto));
    }
}