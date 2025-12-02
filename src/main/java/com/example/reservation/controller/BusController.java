package com.example.reservation.controller;

import com.example.reservation.entity.Bus;
import com.example.reservation.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/buses")
public class BusController {
    @Autowired
    private BusService busService;

    @GetMapping
    public ResponseEntity<List<Bus>> getAllBuses() {
        return new ResponseEntity<>(busService.getAllBuses(), HttpStatus.OK);
    }

    @GetMapping("/search/{locationKeyword}")
    public ResponseEntity<?> searchBusesByLocation(@PathVariable String locationKeyword) {
        List<Bus> buses = busService.searchBusesByLocation(locationKeyword);
        if (buses.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("未找到与'" + locationKeyword + "'相关的公交车信息");
        }
        return new ResponseEntity<>(buses, HttpStatus.OK);
    }
    
    @GetMapping("/search")
    public ResponseEntity<?> searchBusesByLocationParam(@RequestParam String location) {
        List<Bus> buses = busService.searchBusesByLocation(location);
        if (buses.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("未找到与'" + location + "'相关的公交车信息");
        }
        return new ResponseEntity<>(buses, HttpStatus.OK);
    }

    @GetMapping("/{location}")
    public ResponseEntity<Bus> getBusByLocation(@PathVariable String location) {
        Bus bus = busService.getBusByLocation(location);
        return bus != null ? ResponseEntity.ok(bus) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Bus> createBus(@RequestBody Bus bus) {
        return new ResponseEntity<>(busService.saveBus(bus), HttpStatus.CREATED);
    }

    @PutMapping("/{location}")
    public ResponseEntity<Bus> updateBus(@PathVariable String location, @RequestBody Bus bus) {
        Bus existingBus = busService.getBusByLocation(location);
        if (existingBus != null) {
            bus.setLocation(location);
            return new ResponseEntity<>(busService.saveBus(bus), HttpStatus.OK);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{location}")
    public ResponseEntity<Void> deleteBus(@PathVariable String location) {
        busService.deleteBus(location);
        return ResponseEntity.noContent().build();
    }
}