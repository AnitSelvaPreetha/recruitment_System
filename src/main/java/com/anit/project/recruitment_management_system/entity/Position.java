package com.anit.project.recruitment_management_system.entity;


import java.util.List;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "position")
public class Position {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 100, nullable = false)
    private String name;
    @Column(name = "created_datetime", length = 20, nullable = false)
    private String createdDateTime;
    @Column(name = "updated_datetime", length = 20)
    private String updatedDateTime;
    @Column(name = "created_user_id", nullable = false)
    private int createdUserId;

    @Column(name = "updated_user_id")
    private int updatedUserId;

    @Transient
    private String createdUsername;

    @Transient
    private String updatedUsername;

    @OneToMany(mappedBy = "position", cascade = CascadeType.ALL)
    @JsonBackReference
    private List<Vacancy> vacancies;

    public Position(String name, String createdDateTime, int createdUserId) {
        super();
        this.name = name;
        this.createdDateTime = createdDateTime;
        this.createdUserId = createdUserId;
    }

    public Position(String name, String createdDateTime, String updatedDateTime, int createdUserId, int updatedUserId) {
        super();
        this.name = name;
        this.createdDateTime = createdDateTime;
        this.updatedDateTime = updatedDateTime;
        this.createdUserId = createdUserId;
        this.updatedUserId = updatedUserId;
    }

    public Position(int id, String name, String createdDateTime, String updatedDateTime, int createdUserId,
                    int updatedUserId) {
        super();
        this.id = id;
        this.name = name;
        this.createdDateTime = createdDateTime;
        this.updatedDateTime = updatedDateTime;
        this.createdUserId = createdUserId;
        this.updatedUserId = updatedUserId;
    }



}