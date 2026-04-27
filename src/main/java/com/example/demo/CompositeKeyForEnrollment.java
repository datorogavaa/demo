package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class CompositeKeyForEnrollment implements Serializable {
    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "department_id")
    private Long departmentId;

    @Column(name = "course_code")
    private Long courseCode;
}
