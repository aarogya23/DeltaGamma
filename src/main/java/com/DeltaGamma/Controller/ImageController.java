package com.DeltaGamma.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.DeltaGamma.Model.ImageClass;
import com.DeltaGamma.Repository.ImageRepository;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

@Controller
public class ImageController {

    @Autowired
    private ImageRepository imgrepo;

    @GetMapping("/image")
    public String gallery(Model model) {
        // Fetch all images from database
        List<ImageClass> images = imgrepo.findAll();
        
        // Add images to model so they can be accessed in the template
        model.addAttribute("images", images);
        
        return "image";
    }

    @PostMapping("/gallery")
    public String galleryPost(@RequestParam("image") MultipartFile image, Model model){

        try {
            byte[] imgBytes = image.getBytes();

            // Save the image to database
            ImageClass imgobj = new ImageClass();
            String imgString = Base64.getEncoder().encodeToString(imgBytes);
            imgobj.setImage(imgString);

            imgrepo.save(imgobj);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // After saving, redirect to GET method to refresh the page with updated gallery
        return "image";
    }
}