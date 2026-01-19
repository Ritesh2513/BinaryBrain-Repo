package com.App.BinaryBrains.Controller;

import com.App.BinaryBrains.Dto.CourseReviewReqDto;
import com.App.BinaryBrains.Dto.FacultyReviewReqDto;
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
    @PostMapping("/course/{courseId}")
    public CourseReview addCourseReview(@PathVariable Long courseId,
                                        @RequestBody CourseReviewReqDto courseReviewReqDto){
        return courseReviewService.addCourseReview(
                courseReviewReqDto.getUserId(),
                courseId,
                courseReviewReqDto.getRating(),
                courseReviewReqDto.getComment()
        );
    }

    // add Faculty review
    @PostMapping("/faculty/{facultyId}")
    public FacultyReview addFacultyreview(@PathVariable Long facultyId,
                                          @RequestBody FacultyReviewReqDto facultyReviewReqDto){
         return facultyReviewService.addFacultyReview(
                 facultyReviewReqDto.getUserId(),
                 facultyId,
                 facultyReviewReqDto.getRating(),
                 facultyReviewReqDto.getCommnet()
         );
    }
}
