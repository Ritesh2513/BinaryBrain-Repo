package com.App.BinaryBrains.Repository;

import com.App.BinaryBrains.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Long> {
}
