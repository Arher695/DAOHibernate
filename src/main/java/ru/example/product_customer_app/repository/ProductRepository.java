package ru.example.product_customer_app.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<String> getProductName(String name) {
        return entityManager.createQuery(
                        "SELECT o.productName " +
                                "FROM Order o " +
                                "JOIN o.customer c " +
                                "WHERE LOWER(c.name)=LOWER(:name)", String.class)
                .setParameter("name", name)
                .getResultList();
    }

}
