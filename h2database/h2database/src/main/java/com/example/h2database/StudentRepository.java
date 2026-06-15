package com.example.h2database;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
//JpaRepository<Student,Long>
//JpaRepository is a Spring data JPA interface that already has all the common CRUD methods buily in
//* By extending it,your Studentrepository automatically gets method like:
//        save(Student s)  => insert/update a student;
//        findAll() => get all student
//        findById(Long id)  => get one student
//        deleteById(long id) => delete a student
//
// You don't need to write SQL or implement these method yourself - spring generate them at runtime.
//
//<Student,Long>
//the first type parameter(Student) tells JPA which entity this repository manages
//its tied to your Student table;;
//the second type parameter (Long) tells JPA the type of the primary key(id).
//since your Student entity has private has private Long id;,you specify Long
//
//
//public interface StudentRepository
//Its an interface, not a class
//You dont write any code inside - Spring Boot
//automatically creates a working implementation at runtime.;;