package com.example.reservation.controller;

import com.example.reservation.entity.Hotel;
import com.example.reservation.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/hotels")
public class HotelController {
    @Autowired
    private HotelService hotelService;

    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {
        return new ResponseEntity<>(hotelService.getAllHotels(), HttpStatus.OK);
    }

    @GetMapping("/{location}")
    public ResponseEntity<Hotel> getHotelByLocation(@PathVariable String location) {
        Hotel hotel = hotelService.getHotelByLocation(location);
        return hotel != null ? ResponseEntity.ok(hotel) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel) {
        return new ResponseEntity<>(hotelService.saveHotel(hotel), HttpStatus.CREATED);
    }

    @PutMapping("/{location}")
    public ResponseEntity<Hotel> updateHotel(@PathVariable String location, @RequestBody Hotel hotel) {
        Hotel existingHotel = hotelService.getHotelByLocation(location);
        if (existingHotel != null) {
            hotel.setLocation(location);
            return new ResponseEntity<>(hotelService.saveHotel(hotel), HttpStatus.OK);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{location}")
    public ResponseEntity<Void> deleteHotel(@PathVariable String location) {
        hotelService.deleteHotel(location);
        return ResponseEntity.noContent().build();
    }
}