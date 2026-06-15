package com.example.onetone;

import jakarta.persistence.*;

@Entity
public class Student {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        @OneToOne(cascade=CascadeType.ALL)
        @JoinColumn(name = "profile_id")   // FK in student table
        private StudentProfile profile;

        public Student() {
        }

        public Long getId() {
                return id;
        }

        public String getName() {
                return name;
        }

        public StudentProfile getProfile() {
                return profile;
        }

        public void setName(String name) {
                this.name = name;
        }

        public void setProfile(StudentProfile profile) {
                this.profile = profile;
        }



}
