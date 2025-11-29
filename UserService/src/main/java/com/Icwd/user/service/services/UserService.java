package com.Icwd.user.service.services;

import com.Icwd.user.service.entities.Hotel;
import com.Icwd.user.service.entities.Rating;
import com.Icwd.user.service.entities.User;
import com.Icwd.user.service.exception.ResourceNotFoundException;
import com.Icwd.user.service.external.service.HotelService;
import com.Icwd.user.service.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;
    // Save a new user
    public User saveUser(User user) {
        String userId = UUID.randomUUID().toString();
        user.setUserId(userId);
        return repository.save(user);
    }

    // Get a single user with ratings and hotel details
    public User getUser(int userId) {
        User user = repository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        // Fetch ratings of the user from Rating Service
        Rating[] ratingsArray = restTemplate.getForObject(
                "http://RATINGSERVICE/ratings/users/" + user.getUserId(),
                Rating[].class
        );

        logger.info("Ratings for user {}: {}", userId, (Object) ratingsArray);

        List<Rating> ratings = Arrays.stream(ratingsArray)
                .map(rating -> {
                    // Fetch hotel info for each rating from Hotel Service
//                    ResponseEntity<Hotel> response = restTemplate.getForEntity(
//                            "http://HOTELSERVICE/hotels/" + rating.getHotelId(),
//                            Hotel.class  );

                    Hotel hotel = hotelService.getHotel(rating.getHotelId());
//                    logger.info("Hotel fetched for hotelId {}: {}", rating.getHotelId(), hotel);

                    rating.setHotel(hotel);
                    return rating;
                })
                .collect(Collectors.toList());

        user.setRatings(ratings);
        return user;
    }

    // Get all users
    public List<User> getAllUser() {
        return repository.findAll();
    }
}
