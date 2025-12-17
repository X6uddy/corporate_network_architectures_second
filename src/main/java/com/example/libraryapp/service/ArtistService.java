package com.example.libraryapp.service;

import com.example.libraryapp.model.Artist;
import com.example.libraryapp.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistService
{
    @Autowired
    private ArtistRepository artistRepository;

    public List<Artist> getAllArtists()
    {
        return artistRepository.findAll();
    }

    public Optional<Artist> getArtistById(Long id)
    {
        return artistRepository.findById(id);
    }

    public Artist saveArtist(Artist artist)
    {
        return artistRepository.save(artist);
    }

    public void deleteArtist(Long id)
    {
        artistRepository.deleteById(id);
    }
}


