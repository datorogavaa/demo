package com.example.demo;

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
    private Long studentId;
    private Long departmentId;
    private Long courseCode;
}
