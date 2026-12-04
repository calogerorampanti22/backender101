package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;

@Table(name= "professions")
@Entity
@Data
public class Profession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}
