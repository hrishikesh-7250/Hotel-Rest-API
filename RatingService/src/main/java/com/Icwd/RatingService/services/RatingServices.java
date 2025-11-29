package com.Icwd.RatingService.services;

import com.Icwd.RatingService.entities.Rating;
import com.Icwd.RatingService.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RatingServices {

    @Autowired
    private RatingRepository repository;

    public Rating create(Rating rating) {
        // UUID is only set if it's null, so update works safely
        String ratingId= UUID.randomUUID().toString();
        rating.setRatingId(ratingId);
        return repository.save(rating);
    }

    public List<Rating> getRatings() {
        return repository.findAll();
    }

    public List<Rating> getRatingByUserId(String userId) {
        return repository.findByUserId(userId);
    }

    public List<Rating> getRatingByHotelId(String hotelId) {
        return repository.findByHotelId(hotelId);
    }
}
