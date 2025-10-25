package com.example.Rest_API.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "Faculty")
public class Faculty {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long faculty_id;
    private String name;
    private String department;
    private String email;
}
