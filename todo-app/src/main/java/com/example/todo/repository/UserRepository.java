package com.example.todo.repository;

import com.example.todo.entity.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;

import java.util.Optional;

@ApplicationScoped
public class UserRepository {
    @PersistenceContext(unitName = "todoPU")
    private EntityManager em;
    
    
    public List<User> findAll(){
        Query qry = em.createQuery("SELECT u FROM User u"); //JPQJ : Java Persistence Query Language
        
        //Query qrySql = em.createNativeQuery("SELECT * FROM usuarios u");
        //Query qry = em.createNamedQuery("User.findAll");
        
        
        return qry.getResultList();
    }
    
    
    public User findById(Long id){
        //Query qry = em.createQuery("SELECT u FROM User u WHERE u.id = :id");
        
        return em.find(User.class, id);
    }
    

    public Optional<User> findByUsername(String username) {
        try {
            return Optional.of(em.createQuery("select u from User u where lower(u.username) = lower(:username)", User.class)
                    .setParameter("username", username.trim())
                    .getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    public User save(User user) {
        if (user.getId() == null) {
            em.persist(user);
            return user;
        }
        return em.merge(user);
    }
}
