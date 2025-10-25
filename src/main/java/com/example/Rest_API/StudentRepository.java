package com.example.Rest_API;

import com.example.Rest_API.Entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

//    @Query("SELECT * from Student where year_of_study = :year")    //not correct as JPQL (Java Persistence Query Language) is not SQL.

    @Query("SELECT s from Student s where s.year_of_study = :year")
    List<Student> getStudentByYear(@Param("year") int year);
}
