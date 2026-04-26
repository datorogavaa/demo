package com.example.demo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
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

}
