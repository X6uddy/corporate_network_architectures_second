package com.example.libraryapp.repository;

import com.example.libraryapp.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtistRepository extends JpaRepository<Artist, Long>
{
}


