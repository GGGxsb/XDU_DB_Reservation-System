package com.example.reservation.controller;

import com.example.reservation.entity.Flight;
import com.example.reservation.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/flights")
public class FlightController {
    @Autowired
    private FlightService flightService;

    @GetMapping
    public ResponseEntity<List<Flight>> getAllFlights() {
        return new ResponseEntity<>(flightService.getAllFlights(), HttpStatus.OK);
    }

    @GetMapping("/{flightNum}")
    public ResponseEntity<Flight> getFlightByNum(@PathVariable String flightNum) {
        Flight flight = flightService.getFlightByNum(flightNum);
        return flight != null ? ResponseEntity.ok(flight) : ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Flight>> searchFlights(@RequestParam String fromCity, @RequestParam String arivCity) {
        return new ResponseEntity<>(flightService.getFlightsByRoute(fromCity, arivCity), HttpStatus.OK);
    }

    @GetMapping("/search/fuzzy")
    public ResponseEntity<?> fuzzySearchFlights(@RequestParam(required = false) String fromCity, @RequestParam(required = false) String arivCity) {
        List<Flight> flights = flightService.searchFlights(fromCity, arivCity);
        if (flights.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("未找到符合搜索条件的航班信息");
        }
        return new ResponseEntity<>(flights, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Flight> createFlight(@RequestBody Flight flight) {
        return new ResponseEntity<>(flightService.saveFlight(flight), HttpStatus.CREATED);
    }

    @PutMapping("/{flightNum}")
    public ResponseEntity<Flight> updateFlight(@PathVariable String flightNum, @RequestBody Flight flight) {
        Flight existingFlight = flightService.getFlightByNum(flightNum);
        if (existingFlight != null) {
            flight.setFlightNum(flightNum);
            return new ResponseEntity<>(flightService.saveFlight(flight), HttpStatus.OK);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{flightNum}")
    public ResponseEntity<Void> deleteFlight(@PathVariable String flightNum) {
        flightService.deleteFlight(flightNum);
        return ResponseEntity.noContent().build();
    }
}