package com.santhosh.studentapi;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    // List<Student> students = new ArrayList<>();

    private final StudentService service;

    static class StudentControllerService {
        
    }

    public StudentController (StudentService service) {
        this.service=service;
    }

    @GetMapping("/students")
    public ApiResponse<List<Student>> getStudents(){
      //  return repo.findAll();
       List<Student> students = service.getAllStudents();
       return new ApiResponse<>(200,"detail Fetched",students);
       // return service.getAllStudents();
        // return students;
    }

    @PostMapping("/students")
    public ApiResponse<Student> addStudent(@Valid @RequestBody Student student){
      //  students.add(student);
        //return "Student added";
        Student saved = service.addStudent(student);
        return new ApiResponse<>(200,"Student Created",saved);
      // return service.addStudent(student);
       // repo.save(student);
        //return "DB Saved";
    }

    @DeleteMapping("/students/{id}")
    public ApiResponse<String> deleteStudent(@PathVariable int id){
      //  students.removeIf(s -> s.getId() == id);
        //return "Studnet deleted";

        String msg = service.deleteStudent(id);
        return new ApiResponse<>(200,msg,null);
       // repo.deleteById(id);
        //return "Student deleted";
    }

    @PutMapping("/students/{id}")
    public ApiResponse<String> updateStudent(@PathVariable int id, @Valid @RequestBody StudentUpdateRequest request){
        String msg= service.updateStudent(id, request.getName());
        return new ApiResponse<>(200,msg,null);
    }
}
