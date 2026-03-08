package com.he190820.mvc.toeic_web.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_weakness")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UserWeakness {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private QuestionCategory category;

    @Column(name = "wrong_count")
    private Integer wrongCount;

    @Column(name = "total_attempt")
    private Integer totalAttempt;

    private Double accuracy;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}