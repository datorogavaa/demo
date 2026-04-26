package com.example.demo;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class CompositePrimaryKeyForProjectMember  implements Serializable {
    private Long projectId;
    @Enumerated(EnumType.STRING)
    private MemberType memberType;
    private Long memberId;
}
