package com.Icwd.hotel.HotelService.services;

import com.Icwd.hotel.HotelService.entities.Hotel;
import com.Icwd.hotel.HotelService.exception.ResourceNotFoundException;
import com.Icwd.hotel.HotelService.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelService {
    @Autowired
    private HotelRepository repository;

    public Hotel create(Hotel hotel)
    {
        String hotelId= UUID.randomUUID().toString();
        hotel.setId(hotelId);
        return repository.save(hotel);
    }

    public List<Hotel> getAll()
    {
        return repository.findAll();
    }

    public Hotel get(String id)
    {
        return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Resource Not Found !!!"+id));
    }
}
