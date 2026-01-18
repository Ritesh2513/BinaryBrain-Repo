package com.App.BinaryBrains.Service;

import com.App.BinaryBrains.Entity.Course;
import com.App.BinaryBrains.Entity.CourseReview;
import com.App.BinaryBrains.Entity.User;
import com.App.BinaryBrains.Repository.CourceReviewRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CourseReviewService {

    private final CourceReviewRepository courceReviewRepository;
    private final CourseService courseService;
    private final UserService userService;

    public List<CourseReview> getReviewsByCource(Long courceId){
        courseService.getCourseById(courceId);
        return courceReviewRepository.findByCourseId(courceId);
    }

    public CourseReview addCourseReview(Long userid,
                                        Long courseId,
                                        int rating,
                                        String comment) {
        User user = userService.findUserById(userid);
        Course course = courseService.getCourseById(courseId);
        if (rating < 1 || rating > 5) {
            throw new RuntimeException("Rating should be between 1 & 5");
        }

        CourseReview review = new CourseReview();
        review.setUser(user);
        review.setCourse(course);
        review.setRating(rating);
        review.setComment(comment);

        return courceReviewRepository.save(review);


    }

}
