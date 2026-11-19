package com.example.todo.repository;

import com.example.todo.entity.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;

import java.util.Optional;

@ApplicationScoped
public class UserRepository {
    @PersistenceContext(unitName = "todoPU")
    private EntityManager em;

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
