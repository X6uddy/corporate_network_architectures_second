package com.example.libraryapp.repository;

import com.example.libraryapp.model.Picture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PictureRepository extends JpaRepository<Picture, Long>
{
}


