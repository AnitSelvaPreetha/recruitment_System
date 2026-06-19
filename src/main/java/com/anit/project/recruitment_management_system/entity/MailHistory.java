package com.anit.project.recruitment_management_system.entity;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "mail_history")
public class MailHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "mail_subject", nullable = false)
    private String mailSubject;

    @Column(name = "sent_datetime", length = 20, nullable = false)
    private String sentDateTime;

    @ManyToOne(fetch = FetchType.EAGER)
    @JsonManagedReference
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JsonManagedReference
    @JoinColumn(name = "candidate_id", nullable = false)
    private Candidate candidate;

    public MailHistory(String mailSubject, String sentDateTime, User user, Candidate candidate) {
        super();
        this.mailSubject = mailSubject;
        this.sentDateTime = sentDateTime;
        this.user = user;
        this.candidate = candidate;
    }


}