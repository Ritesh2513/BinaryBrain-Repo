package com.App.BinaryBrains.Service;

import com.App.BinaryBrains.Entity.Faculty;
import com.App.BinaryBrains.Entity.FacultyReview;
import com.App.BinaryBrains.Entity.User;
import com.App.BinaryBrains.Repository.FacultyRepository;
import com.App.BinaryBrains.Repository.FacultyReviewRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Service
@AllArgsConstructor
public class FacultyReviewService {
    private final FacultyReviewRepository facultyReviewRepository;
    private final FacultyService facultyService;
    private final UserService userService;

    // adding new revoew to the faculty
    public FacultyReview addFacultyReview(Long userId,
                                          Long facultyId,
                                          int rating ,
                                          String comment){
        User user= userService.findUserById(userId);
        Faculty faculty = facultyService.getFacultyById(facultyId);
        if(rating<1 || rating >5){

            throw new RuntimeException(" Rating should be between 1 & 5");
        }

        FacultyReview facultyReview=new FacultyReview();
        facultyReview.setFaculty(faculty);
        facultyReview.setUser(user);
        facultyReview.setRating(rating);
        facultyReview.setComment(comment);

        return facultyReviewRepository.save(facultyReview);
    }

    public List<FacultyReview> getReviwsByFaculty(Long facultyId){
        // Ensure faculty exists
        facultyService.getFacultyById(facultyId);
        // fetch and return a;; reviews for the faculty
        return facultyReviewRepository.findByFacultyId(facultyId);
    }
}
