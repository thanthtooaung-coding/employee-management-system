package com.javalearning.employeemanagementsystem.shared.data.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "divisions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String code;

    @Column(name = "status_id")
    private Integer statusId;
}
