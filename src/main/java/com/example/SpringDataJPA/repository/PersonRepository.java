package com.example.SpringDataJPA.repository;


import com.example.SpringDataJPA.entity.Person;
import com.example.SpringDataJPA.entity.PersonId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    // Все люди в указанном городе (без учёта регистра)
    @Query("SELECT p FROM Person p WHERE LOWER(p.cityOfLiving) = LOWER(:city)")
    List<Person> getPersonsByCity(@Param("city") String city);

    // Люди младше возраста, отсортированы по возрасту
    @Query("SELECT p FROM Person p WHERE p.age < :age ORDER BY p.age ASC")
    List<Person> getPersonsYoungerThan(@Param("age") int age);

    // Поиск по имени и фамилии → Optional
    @Query("SELECT p FROM Person p WHERE p.name = :name AND p.surname = :surname")
    Optional<Person> findByNameAndSurname(@Param("name") String name, @Param("surname") String surname);
}