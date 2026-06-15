package com.example.stucouman;

import org.springframework.data.jpa.repository.JpaRepository;

interface CourseRepository extends JpaRepository<CourseModel,Long> {
}
