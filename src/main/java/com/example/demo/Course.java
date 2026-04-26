package com.example.demo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course {
    @EmbeddedId
    private CompositeKeyForCourse compositeKeyForCourse;


    private String title;

    @ManyToOne
    private Department department;
}
