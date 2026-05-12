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
    @Query(value = "SELECT * FROM persons WHERE LOWER(city_of_living) = LOWER(:city)", nativeQuery = true)
    List<Person> getPersonsByCity(@Param("city") String city);

    // Люди младше возраста, отсортированы по возрасту
    @Query(value = "SELECT * FROM persons WHERE age < :age ORDER BY age ASC", nativeQuery = true)
    List<Person> getPersonsYoungerThan(@Param("age") int age);

    // Поиск по имени и фамилии → Optional
    @Query(value = "SELECT * FROM persons WHERE name = :name AND surname = :surname", nativeQuery = true)
    Optional<Person> findByNameAndSurname(@Param("name") String name, @Param("surname") String surname);
}