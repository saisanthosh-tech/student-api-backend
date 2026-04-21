package com.santhosh.studentapi;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo){
        this.repo = repo;
    }

    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    public Student addStudent(Student student){
        return repo.save(student);
    }

    public String deleteStudent(int id){
        if(!repo.existsById(id)){
            throw new StudentNotFoundException("Student id not found with "+id);
        }
        repo.deleteById(id);
        return "Deleted";
    }

    public String updateStudent(int id, String name){
        Student existing = repo.findById(id).orElseGet(Student::new);
        existing.setId(id);
        existing.setName(name);
        repo.save(existing);
        return "Student Updated";
    }
}
