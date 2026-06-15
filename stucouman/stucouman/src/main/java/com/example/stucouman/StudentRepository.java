package com.example.stucouman;

import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

interface StudentRepository extends JpaRepository<StudentModel,Long> {
}
