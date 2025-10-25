package com.example.Rest_API.Entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long student_id;
    
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;
    
    @NotBlank(message = "Major is required")
    @Size(min = 2, max = 50, message = "Major must be between 2 and 50 characters")
    private String major;
    
    @NotNull(message = "Year of study is required")
    @Min(value = 1900, message = "Year must be at least 1900")
    @Max(value = 2030, message = "Year must be at most 2030")
    private int year_of_study;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;
}
