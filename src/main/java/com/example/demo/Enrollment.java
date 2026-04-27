package com.example.demo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Enrollment {
    @EmbeddedId
    private CompositeKeyForEnrollment compositeKeyForEnrollment;


    private String semester;
    private Long grade;


    @ManyToOne
    @JoinColumn(name = "student_id")
    @MapsId("studentId")
    private Student student;

    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "department_id", referencedColumnName = "department_id", insertable = false, updatable = false),
            @JoinColumn(name = "course_code", referencedColumnName = "course_code", insertable = false,   updatable = false)
    })
    private Course course;

}
