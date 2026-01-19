package com.App.BinaryBrains.Service;

import com.App.BinaryBrains.Entity.Faculty;
import com.App.BinaryBrains.Repository.FacultyRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Data
public class FacultyService {
    private final FacultyRepository facultyRepository;


//    public FacultyService(FacultyRepository facultyRepository) {
//        this.facultyRepository = facultyRepository;
//    }

    //get all faculty
    public List<Faculty> getAllFaculty(){
        return facultyRepository.findAll();
    }
    // get faculty by id
    public Faculty getFacultyById(Long id){
        return facultyRepository.findById(id).orElseThrow(()->new RuntimeException("Faculty does not exist with id: "+id));
    }
    public boolean facultyExist(Long id){
        return facultyRepository.findById(id).isPresent();
    }

    public Faculty registerFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    // new logic feo get faculty cources
}
