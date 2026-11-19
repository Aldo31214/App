/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.example.todo.repository;

import com.example.todo.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 *
 * @author jcs
 */
@ExtendWith(MockitoExtension.class)
public class UserRepositoryTest {
    
    @Mock
    EntityManager em;
    
    @InjectMocks
    UserRepository repository;
    
    
    
    public UserRepositoryTest() {
    }
    
    
    @BeforeEach
    public void setUp() {
    }
    

    /**
     * Test of findAll method, of class UserRepository.
     */
    @Test
    public void testFindAll() {
        System.out.println("findAll");
        List<User> expResult = List.of(
                new User(),
                new User()
        );
        
        Query qry = Mockito.mock(Query.class);
        
        when(em.createQuery(anyString())).thenReturn(qry);
        when(qry.getResultList()).thenReturn(expResult);
        
        
        List<User> result = repository.findAll();
        assertEquals(expResult, result);
        assertEquals(2, result.size());
    }

    

    /**
     * Test of findByUsername method, of class UserRepository.
     */
    @Test
    public void testFindByUsername() {
        System.out.println("findByUsername");
        TypedQuery<User> qry = Mockito.mock(TypedQuery.class);
        
        when(em.createQuery(anyString(), eq(User.class))).thenReturn(qry);
        when(qry.setParameter(anyString(), any())).thenReturn(qry);
        
        User expUser = User.builder().id(1L).username("Juan").build();
        when(qry.getSingleResult()).thenReturn(expUser);
        
        Optional<User> resultUser = repository.findByUsername("Juan");
        
        assertEquals(Optional.of(expUser), resultUser);
        verify(qry).setParameter("username", "Juan");
    }

    
     @Test
    public void testNoFindByUsername() {
        System.out.println("NotfindByUsername");
        TypedQuery<User> qry = Mockito.mock(TypedQuery.class);
        
        when(em.createQuery(anyString(), eq(User.class))).thenReturn(qry);
        when(qry.setParameter(anyString(), any())).thenReturn(qry);
        
        when(qry.getSingleResult()).thenThrow(new NoResultException());
        
        Boolean result = repository.findByUsername("Juan").isEmpty();
        
        assertEquals(Boolean.TRUE, result);
    }
    
    
    @Test
    public void testSave() {
        System.out.println("save");
        User expUser = new User();
        User result = repository.save(expUser);
        
        assertSame(expUser, result);
        verify(em).persist(expUser);
        verify(em, Mockito.never()).merge(any());
    }
    
    @Test
    @DisplayName("Merge de un usuario")
    public void testMerge() {
        System.out.println("save - merge");
        User expUser = User.builder().id(4L).build();
        
        when(em.merge(expUser)).thenReturn(expUser);
        
        User result = repository.save(expUser);
        
        assertSame(expUser, result);
        verify(em).merge(expUser);
        verify(em, Mockito.never()).persist(any());
    }
    
    @Test
    public void testFindById() {
        Long id = 1L;
        User expUsr = User.builder().nombre("Juan").build();
        
        when(em.find(User.class, id)).thenReturn(expUsr);
        
        User result = repository.findById(id);
        
        assertNotNull(result);
        assertSame(expUsr, result);
        verify(em).find(User.class, id);
        
    }
    
    
    @Test
    public void testNoFindById() {
        Long id = 999L;
        when(em.find(User.class, id)).thenReturn(null);
        
        User result = repository.findById(id);
        
        assertNull(result);
        verify(em).find(User.class, id);
        
    }
}
