package com.anit.project.recruitment_management_system.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "reviews")
public class Reviews {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "review", length = 300, nullable = false)
    private String review;
    @Column(name = "review_by", nullable = false)
    private int reviewBy;
    @Column(name = "reviewed_datetime", length = 20, nullable = false)
    private String reviewedDateTime;

    @ManyToOne
    @JoinColumn(name = "candidate_interview_id", nullable = false)
    @JsonBackReference
    private CandidateInterview candidateInterview;


}