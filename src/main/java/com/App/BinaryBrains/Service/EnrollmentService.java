package com.App.BinaryBrains.Service;

import com.App.BinaryBrains.Entity.Course;
import com.App.BinaryBrains.Entity.Enrollment;
import com.App.BinaryBrains.Entity.EnrollmentStatus;
import com.App.BinaryBrains.Entity.User;
import com.App.BinaryBrains.Repository.EnrollmentRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final UserService userService;
    private final CourseService courseService;

//  private EnrollmentService(
//          EnrollmentRepository enrollmentRepository,
//          UserService userService,
//          CourseService courseService
//  ){
//      this.enrollmentRepository= enrollmentRepository;
//  }

  public Enrollment EnrollUserInCourse(Long userId,Long courseId){
      // for getting all dates of user
      User user= userService.findUserById(userId);
      // for getting all detaild of the course
      Course course= courseService.getCourseById(courseId);

      // create new enrollment useing user details and course details
      Enrollment enrollment= new Enrollment();
      enrollment.setUser(user);
      enrollment.setCourse(course);
      enrollment.setStatus(EnrollmentStatus.ENTOLLED);
      enrollment.setEnrollmentDate(LocalDateTime.now());

      return enrollment;
  }

  public List<Enrollment> getUserEnrollments(Long userId){
      userService.findUserById(userId);
      //hew we want to search all enrollment with this userid-
      return enrollmentRepository.findByUserId(userId);
  }

  public List<Enrollment> getCompletedCourses(Long userid){
      List<Enrollment> enrollments= enrollmentRepository.findByUserId(userid);
      // filter out all enrollemnts with enrollment status COMPLETE;
      return enrollments.stream()
              .filter(enrollment -> enrollment.getStatus()==EnrollmentStatus.COMPLETE)
              .collect(Collectors.toList());
  }

  public void markCourseAsComplete(Long entollmentId){
      Enrollment enrollment= enrollmentRepository.findById(entollmentId)
              .orElseThrow(()->new RuntimeException("No Enrollment of this id:"+entollmentId ));

      enrollment.setStatus(EnrollmentStatus.COMPLETE);
      enrollmentRepository.save(enrollment);

  }


}
