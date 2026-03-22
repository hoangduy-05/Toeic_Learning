package com.he190820.mvc.toeic_web.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "question_categories")
@Getter
@Setter @NoArgsConstructor @AllArgsConstructor
public class QuestionCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;
}
    