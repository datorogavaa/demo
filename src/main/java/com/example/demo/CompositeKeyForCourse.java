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
public class CompositeKeyForCourse implements Serializable {
    private Long departmentId;
    private Long courseCode;
}

