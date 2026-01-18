package com.App.BinaryBrains.Repository;

import com.App.BinaryBrains.Entity.FacultyReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacultyReviewRepository extends JpaRepository<FacultyReview,Long> {
    List<FacultyReview> findByFacultyId(Long id);
}
