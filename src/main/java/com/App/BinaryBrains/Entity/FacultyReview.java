package com.App.BinaryBrains.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor @NoArgsConstructor
public class FacultyReview {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "faculty_id",nullable = false)
    private Faculty faculty;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    private int rating;

    @Lob
    private String comment;
}
