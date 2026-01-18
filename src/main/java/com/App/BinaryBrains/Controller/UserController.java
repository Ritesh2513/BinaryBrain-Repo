package com.App.BinaryBrains.Controller;

import com.App.BinaryBrains.Entity.Enrollment;
import com.App.BinaryBrains.Entity.User;
import com.App.BinaryBrains.Service.EnrollmentService;
import com.App.BinaryBrains.Service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/bb/user")
public class UserController {
    private UserService userService;
    private EnrollmentService enrollmentService;

    //get user profile
    @GetMapping("/{id}")
    public User getUserProfile(@PathVariable Long id){
      return   userService.findUserById(id);
    }

    // get user enrollments
    @GetMapping("/{userId}/enrollments")
    public List<Enrollment> getUserEnrollments(@PathVariable Long userId){
        return enrollmentService.getUserEnrollments(userId);
    }






}
