package com.example.Rest_API;

import com.example.Rest_API.Entities.Student;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RestControllers {

    private final StudentService studentService;

    @GetMapping("/getList")
    public List<Student> getStudentList(){
        return studentService.getStudentList();
    }

    @GetMapping("/hello")
    public String hello(){
        return "Hello world!";
    }

    @PostMapping("/addStudent")
    public ResponseEntity<Student> add(@Valid @RequestBody Student student) throws Exception{
        Student savedStudent = studentService.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    @GetMapping("/student/{year}")
    public List<Student> getListOfStudentByYear(@PathVariable int year){
        return studentService.getStudentByYear(year);
    }

    @PutMapping("/student/{student_id}")
    public ResponseEntity<Student> updateDetails(@PathVariable long student_id, @Valid @RequestBody Student student) throws Exception{
        Student updatedStudent = studentService.updateStudentDetails(student_id, student);
        return ResponseEntity.ok(updatedStudent);
    }

    
}
