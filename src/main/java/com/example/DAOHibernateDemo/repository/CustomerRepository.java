package com.example.DAOHibernateDemo.repository;

import com.example.DAOHibernateDemo.entity.Customer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CustomerRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // Возвращает список клиентов, проживающих в указанном городе
    public List<Customer> getPersonsByCity(String city) {
        TypedQuery<Customer> typedQuery = entityManager.createQuery(
                "SELECT c FROM Customer c WHERE LOWER(c.city) = LOWER(:city)", Customer.class);
        typedQuery.setParameter("city", city);
        return typedQuery.getResultList();

    }
}
