package com.App.BinaryBrains.Repository;

import com.App.BinaryBrains.Entity.CourseReview;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourceReviewRepository extends JpaRepository<CourseReview,Long> {

    List<CourseReview> findByCourseId(Long id);
}
