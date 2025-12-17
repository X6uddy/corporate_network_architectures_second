package com.example.libraryapp.service;

import com.example.libraryapp.model.Picture;
import com.example.libraryapp.repository.PictureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PictureService
{
    @Autowired
    private PictureRepository pictureRepository;

    public List<Picture> getAllPictures()
    {
        return pictureRepository.findAll();
    }

    public Optional<Picture> getPictureById(Long id)
    {
        return pictureRepository.findById(id);
    }

    public Picture savePicture(Picture picture)
    {
        return pictureRepository.save(picture);
    }

    public void deletePicture(Long id)
    {
        pictureRepository.deleteById(id);
    }
}


