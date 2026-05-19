package com.example.studentapi.controller;

import com.example.studentapi.entity.Student;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // ADD STUDENT
    @PostMapping
    public Student addStudent(@RequestBody Student student) {

        return studentRepository.save(student);
    }

    // GET ALL STUDENTS
    @GetMapping
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    // UPDATE STUDENT
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student updatedStudent) {

        Student student = studentRepository.findById(id).orElse(null);

        if (student != null) {

            student.setName(updatedStudent.getName());
            student.setCourse(updatedStudent.getCourse());
            student.setAge(updatedStudent.getAge());

            return studentRepository.save(student);
        }

        return null;
    }

    // DELETE STUDENT
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentRepository.deleteById(id);

        return "Student Deleted Successfully";
    }
}