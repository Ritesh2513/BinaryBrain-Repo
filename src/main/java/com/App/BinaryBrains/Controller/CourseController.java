package com.App.BinaryBrains.Controller;

import com.App.BinaryBrains.Entity.Course;
import com.App.BinaryBrains.Entity.CourseReview;
import com.App.BinaryBrains.Entity.Enrollment;
import com.App.BinaryBrains.Service.CourseReviewService;
import com.App.BinaryBrains.Service.CourseService;
import com.App.BinaryBrains.Service.EnrollmentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/bb/cources")
public class CourseController {
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final CourseReviewService courseReviewService;


    // get course by id
    @GetMapping("/{courseId}")
    public Course getCourse(@PathVariable Long courseId){
        return courseService.getCourseById(courseId);
    }

    //enroll user in course
    @PostMapping("/{courseId}/enroll")
    public Enrollment enrollCourse(@PathVariable Long courseId,
                                   @RequestParam Long userId){
        return enrollmentService.EnrollUserInCourse(userId,courseId);
    }

    //get course review
    @GetMapping("/{courseId}/reviews")
    public List<CourseReview> getCourseReview(@PathVariable Long courseId){
        return courseReviewService.getReviewsByCource(courseId);
    }
}
