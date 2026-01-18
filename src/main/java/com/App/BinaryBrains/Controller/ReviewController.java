package com.App.BinaryBrains.Controller;

import com.App.BinaryBrains.Entity.Course;
import com.App.BinaryBrains.Entity.CourseReview;
import com.App.BinaryBrains.Entity.FacultyReview;
import com.App.BinaryBrains.Service.CourseReviewService;
import com.App.BinaryBrains.Service.FacultyReviewService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/bb/reviews")
public class ReviewController {
    private final FacultyReviewService facultyReviewService;
    private final CourseReviewService courseReviewService;

    // Add course Review
    @PostMapping("/cource")
    public CourseReview addCourseReview(@RequestParam Long courseId,
                                        @RequestParam Long userId,
                                        @RequestParam int rating,
                                        @RequestParam String comment){
        return courseReviewService.addCourseReview(courseId, userId, rating, comment);
    }

    // add Faculty review

    public FacultyReview addFacultyreview(@RequestParam Long userId,
                                          @RequestParam Long facultyId,
                                          @RequestParam int rating,
                                          @RequestParam String comment){
        return facultyReviewService.addFacultyReview(userId, facultyId, rating, comment);
    }
}
