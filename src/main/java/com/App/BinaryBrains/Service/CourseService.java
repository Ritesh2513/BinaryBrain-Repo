package com.App.BinaryBrains.Service;

import com.App.BinaryBrains.Entity.Course;
import com.App.BinaryBrains.Entity.CourseReview;
import com.App.BinaryBrains.Repository.CourseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    // register course
    public Course registerCourse(Course course){
        return courseRepository.save(course);
    }

    // get all cources
    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    // get course by id
    public Course getCourseById(Long id){
        return courseRepository.findById(id).orElseThrow(()->new RuntimeException("Course Not Found"));
    }

    //one more to validate if course exists
}
