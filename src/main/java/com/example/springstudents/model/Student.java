package com.example.springstudents.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.Period;


@Data
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    @Column(unique = true)
    private String email;

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears() + 1;
    }

    @Transient
    private int age;

}
