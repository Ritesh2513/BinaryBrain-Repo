package com.App.BinaryBrains.Controller;

import com.App.BinaryBrains.Entity.Faculty;
import com.App.BinaryBrains.Entity.FacultyReview;
import com.App.BinaryBrains.Service.FacultyReviewService;
import com.App.BinaryBrains.Service.FacultyService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/bb/faculty")
public class FacultyController {
    private final FacultyService facultyService;
    private final FacultyReviewService facultyReviewService;

    // get faculty
    @GetMapping("/{faculryId}")
    public Faculty getFaculty(@PathVariable Long facultyId){
        return facultyService.getFacultyById(facultyId);
    }
    //get All faculty
    @GetMapping
    public List<Faculty> getAllFaculty(){
        return facultyService.getAllFaculty();
    }

    //get faculty reviews
    @GetMapping("/{faculryId}/reviews")
    public List<FacultyReview> getFacultyReviews(@PathVariable Long facultyId){
        return facultyReviewService.getReviwsByFaculty(facultyId);
    }



}
