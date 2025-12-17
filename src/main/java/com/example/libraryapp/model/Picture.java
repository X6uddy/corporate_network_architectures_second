package com.example.libraryapp.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "picture", schema = "work")
@Data
public class Picture
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(name = "year")
    private int year;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Artist artist;
}


