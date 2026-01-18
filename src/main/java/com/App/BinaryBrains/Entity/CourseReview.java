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
@Table(name = "Course_Reviews")
public class CourseReview {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private  User user;

    @ManyToOne
    @JoinColumn(name = "cource_id",nullable = false)
    private Course course;

    private int rating;

    @Lob
    private String comment;
}
