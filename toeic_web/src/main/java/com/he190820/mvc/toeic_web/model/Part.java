package com.he190820.mvc.toeic_web.model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "parts")
@Getter
@Setter @NoArgsConstructor @AllArgsConstructor
public class Part {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "part_number", nullable = false, unique = true)
    private Integer partNumber;

    @Column(length = 100)
    private String name;
}
