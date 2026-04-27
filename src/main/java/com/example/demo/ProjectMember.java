package com.example.demo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectMember {
    @EmbeddedId
    private CompositePrimaryKeyForProjectMember compositePrimaryKeyForProjectMember;
    private String role;



    @ManyToOne
    @MapsId("projectId")
    @JoinColumn(name = "project_id")
    private ResearchProject researchProject;

}
