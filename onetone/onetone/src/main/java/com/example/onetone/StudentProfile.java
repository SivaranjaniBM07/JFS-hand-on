package com.example.onetone;

import jakarta.persistence.*;

@Entity
public class StudentProfile {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String email;
        @OneToOne(mappedBy = "profile")
        private Student student;

        public StudentProfile() {
        }

        public Long getId() {
                return id;
        }

        public String getEmail() {
                return email;
        }

        public Student getStudent() {
                return student;
        }

        public void setEmail(String email) {
                this.email = email;
        }

        public void setStudent(Student student) {
                this.student = student;
        }
}
