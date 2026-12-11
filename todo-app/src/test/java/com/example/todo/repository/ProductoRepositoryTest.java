/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.todo.repository;

import com.example.todo.entity.Producto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class ProductoRepositoryTest {

    private static void inject(Object target, String field, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(field);
        f.setAccessible(true);
        f.set(target, value);
    }

    private Producto sample(Long id) {
        return Producto.builder()
                .id(id)
                .sku("SKU-" + id)
                .nombre("Sensor")
                .categoria("Sensores")
                .descripcion("Desc")
                .precio(new BigDecimal("100.00"))
                .stock(5)
                .build();
    }

    @Test
    @SuppressWarnings("unchecked")
    void consultasYPersistenciaCubrenTodasLasRamas() throws Exception {
        EntityManager em = mock(EntityManager.class);
        TypedQuery<Producto> prodQuery = mock(TypedQuery.class);
        TypedQuery<String> catQuery = mock(TypedQuery.class);

        Producto p1 = sample(1L);
        when(em.find(Producto.class, 1L)).thenReturn(p1);
        when(em.createQuery(anyString(), eq(Producto.class))).thenReturn(prodQuery);
        when(prodQuery.setParameter(anyString(), any())).thenReturn(prodQuery);
        when(prodQuery.getResultList()).thenReturn(List.of(p1));

        when(em.createQuery(anyString(), eq(String.class))).thenReturn(catQuery);
        when(catQuery.getResultList()).thenReturn(List.of("Sensores"));

        ProductoRepository repo = new ProductoRepository();
        inject(repo, "em", em);

        assertNull(repo.findById(null));
        assertEquals(p1, repo.findById(1L));
        assertEquals(1, repo.findAllOrdered().size());
        assertEquals(List.of("Sensores"), repo.findCategories());

        // Filtros: sin filtros, solo categoría, solo texto, y ambos con espacios
        assertEquals(1, repo.findByFilters(null, "  ").size());
        assertEquals(1, repo.findByFilters("Sensores", null).size());
        assertEquals(1, repo.findByFilters(" ", "DHT").size());
        assertEquals(1, repo.findByFilters(" Sensores ", " DHT ").size());
        verify(prodQuery, times(2)).setParameter("categoria", "Sensores");
        verify(prodQuery, times(2)).setParameter("texto", "%DHT%");

        // Guardar nuevo (persist) y existente (merge)
        Producto nuevo = sample(null);
        when(em.merge(p1)).thenReturn(p1);
        assertSame(nuevo, repo.save(nuevo));
        verify(em).persist(nuevo);
        assertEquals(p1, repo.save(p1));
        verify(em).merge(p1);

        // Eliminar cuando está gestionado y cuando no lo está
        when(em.contains(p1)).thenReturn(true);
        repo.delete(p1);
        verify(em).remove(p1);

        Producto detached = sample(2L);
        when(em.contains(detached)).thenReturn(false);
        when(em.merge(detached)).thenReturn(detached);
        repo.delete(detached);
        verify(em).remove(detached);
    }
}