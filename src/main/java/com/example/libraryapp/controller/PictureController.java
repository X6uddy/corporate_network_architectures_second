package com.example.libraryapp.controller;

import com.example.libraryapp.model.Picture;
import com.example.libraryapp.service.PictureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pictures")
public class PictureController
{
    @Autowired
    private PictureService pictureService;

    @GetMapping
    public List<Picture> getAllPictures()
    {
        return pictureService.getAllPictures();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Picture> getPictureById(@PathVariable Long id)
    {
        return pictureService.getPictureById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Picture createPicture(@RequestBody Picture picture)
    {
        return pictureService.savePicture(picture);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Picture> updatePicture(@PathVariable Long id, @RequestBody Picture pictureDetails)
    {
        return pictureService.getPictureById(id)
                .map(picture ->
                {
                    picture.setTitle(pictureDetails.getTitle());
                    picture.setYear(pictureDetails.getYear());
                    picture.setArtist(pictureDetails.getArtist());
                    return ResponseEntity.ok(pictureService.savePicture(picture));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePicture(@PathVariable Long id)
    {
        pictureService.deletePicture(id);
        return ResponseEntity.noContent().build();
    }
}


