package com.anit.project.recruitment_management_system.entity;



import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vacancy")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Vacancy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(columnDefinition = "LONGTEXT", nullable = false)
    private String requirement;
    @Column(columnDefinition = "LONGTEXT", nullable = false)
    private String responsibility;
    @Column(columnDefinition = "LONGTEXT", nullable = false)
    private String description;
    @Column(columnDefinition = "LONGTEXT")
    private String preference;
    @Column(length = 70, nullable = false)
    private String startWorkingDay;
    @Column(length = 70, nullable = false)
    private String endWorkingDay;
    @Column(length = 50, nullable = false)
    private String startWorkingHour;
    @Column(length = 50, nullable = false)
    private String endWorkingHour;
    @Column(length = 50, nullable = false)
    private String salary;
    @Column(nullable = false)
    private int count;
    @Column(length = 50, nullable = false)
    private String type;
    @Column(name = "reopen_status")
    private boolean reopenStatus;

    private boolean reopened;

    @Column(name = "created_date", nullable = false)
    private LocalDate createdDate;

    @Column(name = "created_time", nullable = false)
    private LocalTime createdTime;

    @Column(name = "updated_date")
    private LocalDate updatedDate;

    @Column(name = "updated_time")
    private LocalTime updatedTime;

    @Column(name = "created_user_id", nullable = false)
    private int createdUserId;

    @Column(name = "updated_user_id")
    private int updatedUserId;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(nullable = false)
    private boolean active;

    @Column(nullable = false)
    private boolean urgent;

    @Column(name = "reopen_date")
    private LocalDate reopenDate;

    @Column(name = "reopen_time")
    private LocalTime reopenTime;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "department_id", nullable = false)
    @JsonManagedReference
    private Department department;

    @OneToMany(mappedBy = "vacancy", cascade = CascadeType.ALL)
    @JsonBackReference
    private List<Candidate> candidates;

    @OneToMany(mappedBy = "vacancy", cascade = CascadeType.ALL)
    @JsonBackReference
    private List<Notification> notification;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "position_id", nullable = false)
    @JsonManagedReference
    private Position position;

    public Vacancy(String requirement, String responsibility, String description, String preference,
                   String startWorkingDay, String endWorkingDay, String startWorkingHour, String endWorkingHour, String salary,
                   int count, String type, boolean reopenStatus, boolean reopened, LocalDate createdDate,
                   LocalTime createdTime, LocalDate updatedDate, LocalTime updatedTime, int createdUserId, int updatedUserId,
                   LocalDate dueDate, boolean active, boolean urgent, LocalDate reopenDate, LocalTime reopenTime,
                   Department department, List<Candidate> candidates, Position position) {
        super();
        this.requirement = requirement;
        this.responsibility = responsibility;
        this.description = description;
        this.preference = preference;
        this.startWorkingDay = startWorkingDay;
        this.endWorkingDay = endWorkingDay;
        this.startWorkingHour = startWorkingHour;
        this.endWorkingHour = endWorkingHour;
        this.salary = salary;
        this.count = count;
        this.type = type;
        this.reopenStatus = reopenStatus;
        this.createdDate = createdDate;
        this.createdTime = createdTime;
        this.updatedDate = updatedDate;
        this.updatedTime = updatedTime;
        this.createdUserId = createdUserId;
        this.updatedUserId = updatedUserId;
        this.dueDate = dueDate;
        this.reopenDate = reopenDate;
        this.reopenTime = reopenTime;
        this.department = department;
        this.candidates = candidates;
        this.position = position;
        this.active = active;
        this.urgent = urgent;
        this.reopened = reopened;
    }

    public Vacancy(long id, String requirement, String responsibility, String description, String preference,
                   String startWorkingDay, String endWorkingDay, String startWorkingHour, String endWorkingHour, String salary,
                   int count, String type, boolean reopenStatus, boolean reopened, LocalDate createdDate,
                   LocalTime createdTime, LocalDate updatedDate, LocalTime updatedTime, int createdUserId, int updatedUserId,
                   LocalDate dueDate, boolean active, boolean urgent, LocalDate reopenDate, LocalTime reopenTime,
                   Department department, List<Candidate> candidates, Position position) {
        super();
        this.id = id;
        this.requirement = requirement;
        this.responsibility = responsibility;
        this.description = description;
        this.preference = preference;
        this.startWorkingDay = startWorkingDay;
        this.endWorkingDay = endWorkingDay;
        this.startWorkingHour = startWorkingHour;
        this.endWorkingHour = endWorkingHour;
        this.salary = salary;
        this.count = count;
        this.type = type;
        this.reopenStatus = reopenStatus;
        this.createdDate = createdDate;
        this.createdTime = createdTime;
        this.updatedDate = updatedDate;
        this.updatedTime = updatedTime;
        this.createdUserId = createdUserId;
        this.updatedUserId = updatedUserId;
        this.dueDate = dueDate;
        this.reopenDate = reopenDate;
        this.reopenTime = reopenTime;
        this.department = department;
        this.candidates = candidates;
        this.position = position;
        this.active = active;
        this.urgent = urgent;
        this.reopened = reopened;
    }


}