package com.anit.project.recruitment_management_system.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "interview")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Interview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "start_time", length = 20, nullable = false)
    private String startTime;

    @Column(name = "end_time", length = 20, nullable = false)
    private String endTime;

    @Column(name = "type", length = 20, nullable = false)
    private String type;

    @Column(name = "location", length = 255)
    private String location;

    @Column(name = "stage", nullable = false)
    private int stage;

    @Column(name = "status", nullable = false)
    private boolean status;

    @Column(name = "created_datetime", length = 20, nullable = false)
    private String createdDateTime;

    @Column(name = "updated_datetime", length = 20)
    private String updatedDateTime;

    @Column(name = "created_user_id", nullable = false)
    private int createdUserId;

    @Column(name = "updated_user_id")
    private int updatedUserId;

    @Column(name = "canceled_datetime", length = 20)
    private String canceledDateTime;

    @Column(name = "canceled_user_id")
    private int canceledUserId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "vacany_id", nullable = false)
    @JsonManagedReference
    private Vacancy vacancy;

    @JsonIgnoreProperties("interviews")
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "interview_user", joinColumns = @JoinColumn(name = "interview_id"), inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<User> users = new ArrayList<User>();

    @OneToMany(mappedBy = "interview", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonBackReference
    private List<CandidateInterview> candidateInterviews = new ArrayList<>();

    public List<CandidateInterview> getCandidateInterviews() {
        return candidateInterviews;
    }

    public void setCandidateInterviews(List<CandidateInterview> candidateInterviews) {
        this.candidateInterviews = candidateInterviews;
    }

    @Transient
    public String getPositionName() {
        if (vacancy != null && vacancy.getPosition() != null) {
            return vacancy.getPosition().getName();
        }
        return null;
    }
    public Interview(LocalDate startDate, LocalDate endDate, String startTime, String endTime, String type,
                     String location, int stage) {
        super();
        this.startDate = startDate;
        this.endDate = endDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.type = type;
        this.location = location;
        this.stage = stage;
    }

}