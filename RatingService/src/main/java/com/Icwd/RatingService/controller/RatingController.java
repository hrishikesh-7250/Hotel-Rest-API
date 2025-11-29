package com.Icwd.RatingService.controller;

import com.Icwd.RatingService.entities.Rating;
import com.Icwd.RatingService.services.RatingServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingServices services;

    // Create Rating
    @PostMapping
    public ResponseEntity<Rating> createRating(@RequestBody Rating rating) {
        Rating created = services.create(rating);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // Get Ratings by User ID
    @GetMapping("/users/{userId}")
    public ResponseEntity<List<Rating>> getRatingsByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(services.getRatingByUserId(userId));
    }

    // Get Ratings by Hotel ID
    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>> getRatingsByHotelId(@PathVariable String hotelId) {
        return ResponseEntity.ok(services.getRatingByHotelId(hotelId));
    }

    // Get All Ratings
    @GetMapping
    public ResponseEntity<List<Rating>> findAll() {
        return ResponseEntity.ok(services.getRatings());
    }
}
