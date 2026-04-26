package com.example.demo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class ProjectMember {
    @EmbeddedId
    private CompositePrimaryKeyForProjectMember compositePrimaryKeyForProjectMember;
    private String role;

    @ManyToOne
    private ResearchProject researchProjects;
}
