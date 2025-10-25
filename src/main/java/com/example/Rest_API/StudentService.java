package com.example.Rest_API;

import com.example.Rest_API.Entities.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {
    final StudentRepository studentRepository;

    List<Student> getStudentList(){
        return studentRepository.findAll();
    }
    void add(Student student) throws Exception{
        try{
            studentRepository.save(student);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    List<Student> getStudentByYear(int year){
        return studentRepository.getStudentByYear(year);
    }

    String updateStudentDetails(long id, Student student){
        Optional<Student> maybe=studentRepository.findById(id);
        if(maybe.isEmpty()){
            return "Student with this id,does not exist.";
        }
        Student student1=maybe.get();
        student1.setName(student.getName());
        student1.setEmail(student.getEmail());
        student1.setMajor(student.getMajor());
        student1.setYear_of_study(student.getYear_of_study());
        try{
            studentRepository.save(student1);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Updated";
    }

    String removeStudent(long id) throws Exception{
        Optional<Student> maybe=studentRepository.findById(id);
        if(maybe.isEmpty()){
            return "Student with this id,does not exist.";
        }
        try{
            studentRepository.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "deleted success!";
    }
}
