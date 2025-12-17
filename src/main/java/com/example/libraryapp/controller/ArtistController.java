package com.example.libraryapp.controller;

import com.example.libraryapp.model.Artist;
import com.example.libraryapp.service.ArtistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artists")
public class ArtistController
{
    @Autowired
    private ArtistService artistService;

    @GetMapping
    public List<Artist> getAllArtists()
    {
        return artistService.getAllArtists();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artist> getArtistById(@PathVariable Long id)
    {
        return artistService.getArtistById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Artist createArtist(@RequestBody Artist artist)
    {
        return artistService.saveArtist(artist);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artist> updateArtist(@PathVariable Long id, @RequestBody Artist artistDetails)
    {
        return artistService.getArtistById(id)
                .map(artist ->
                {
                    artist.setFullName(artistDetails.getFullName());
                    artist.setBirthDate(artistDetails.getBirthDate());
                    return ResponseEntity.ok(artistService.saveArtist(artist));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArtist(@PathVariable Long id)
    {
        artistService.deleteArtist(id);
        return ResponseEntity.noContent().build();
    }
}


