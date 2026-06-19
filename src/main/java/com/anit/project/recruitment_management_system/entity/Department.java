package com.anit.project.recruitment_management_system.entity;

import java.util.List;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table
@NoArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @Column(name = "created_datetime", length = 20, nullable = false)
    private String createdDateTime;

    @Column(name = "updated_datetime", length = 20)
    private String updatedDateTime;

    @Column(name = "created_user_id", nullable = false)
    private int createdUserId;

    @Column(name = "updated_user_id")
    private int updatedUserId;

    @JsonBackReference
    @OneToMany(mappedBy = "department")
    private List<User> users;

    @OneToMany(mappedBy = "department")
    @JsonBackReference
    private List<Vacancy> vacancies;

    @Transient
    private String createdUsername;

    @Transient
    private String updatedUsername;
    }
