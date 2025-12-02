package com.example.reservation.controller;

import com.example.reservation.entity.Reservation;
import com.example.reservation.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    @Autowired
    private ReservationService reservationService;

    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {
        return new ResponseEntity<>(reservationService.getAllReservations(), HttpStatus.OK);
    }

    @GetMapping("/{resvKey}")
    public ResponseEntity<Reservation> getReservationByKey(@PathVariable String resvKey) {
        Reservation reservation = reservationService.getReservationByKey(resvKey);
        return reservation != null ? ResponseEntity.ok(reservation) : ResponseEntity.notFound().build();
    }

    @GetMapping("/customer/{custName}")
    public ResponseEntity<List<Reservation>> getReservationsByCustomer(@PathVariable String custName) {
        return new ResponseEntity<>(reservationService.getReservationsByCustomer(custName), HttpStatus.OK);
    }

    @GetMapping("/type/{resvType}")
    public ResponseEntity<List<Reservation>> getReservationsByType(@PathVariable int resvType) {
        return new ResponseEntity<>(reservationService.getReservationsByType(resvType), HttpStatus.OK);
    }

    @GetMapping("/customer/{custName}/type/{resvType}")
    public ResponseEntity<List<Reservation>> getReservationsByCustomerAndType(@PathVariable String custName, @PathVariable int resvType) {
        return new ResponseEntity<>(reservationService.getReservationsByCustomerAndType(custName, resvType), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> createReservation(@RequestBody ReservationRequest request) {
        String resvKey = reservationService.makeReservation(request.getCustName(), request.getResvType(), request.getResourceKey());
        if (resvKey != null) {
            return new ResponseEntity<>(resvKey, HttpStatus.CREATED);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Reservation failed. Resource may be fully booked.");
        }
    }

    @DeleteMapping("/{resvKey}")
    public ResponseEntity<Void> cancelReservation(@PathVariable String resvKey, @RequestParam int resvType, @RequestParam String resourceKey) {
        boolean success = reservationService.cancelReservation(resvKey, resvType, resourceKey);
        if (success) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/route/{custName}")
    public ResponseEntity<List<Reservation>> getCustomerTravelRoute(@PathVariable String custName) {
        return new ResponseEntity<>(reservationService.getCustomerTravelRoute(custName), HttpStatus.OK);
    }

    @GetMapping("/route/{custName}/check")
    public ResponseEntity<Boolean> checkRouteCompleteness(@PathVariable String custName) {
        return new ResponseEntity<>(reservationService.checkRouteCompleteness(custName), HttpStatus.OK);
    }

    // 内部类用于接收预订请求
    public static class ReservationRequest {
        private String custName;
        private int resvType;
        private String resourceKey;

        public String getCustName() {
            return custName;
        }

        public void setCustName(String custName) {
            this.custName = custName;
        }

        public int getResvType() {
            return resvType;
        }

        public void setResvType(int resvType) {
            this.resvType = resvType;
        }

        public String getResourceKey() {
            return resourceKey;
        }

        public void setResourceKey(String resourceKey) {
            this.resourceKey = resourceKey;
        }
    }
}