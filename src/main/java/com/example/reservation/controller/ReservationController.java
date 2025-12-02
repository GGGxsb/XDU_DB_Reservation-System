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
    public ResponseEntity<?> getReservationsByCustomer(@PathVariable String custName) {
        List<Reservation> reservations = reservationService.getReservationsByCustomer(custName);
        if (reservations.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("未找到客户'" + custName + "'的预订记录");
        }
        return new ResponseEntity<>(reservations, HttpStatus.OK);
    }

    @GetMapping("/customer/search/{nameKeyword}")
    public ResponseEntity<?> searchReservationsByCustomer(@PathVariable String nameKeyword) {
        List<Reservation> reservations = reservationService.searchReservationsByCustomer(nameKeyword);
        if (reservations.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("未找到与'" + nameKeyword + "'相关的预订记录");
        }
        return new ResponseEntity<>(reservations, HttpStatus.OK);
    }

    @GetMapping("/type/{resvType}")
    public ResponseEntity<?> getReservationsByType(@PathVariable int resvType) {
        List<Reservation> reservations = reservationService.getReservationsByType(resvType);
        if (reservations.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("未找到类型为'" + resvType + "'的预订记录");
        }
        return new ResponseEntity<>(reservations, HttpStatus.OK);
    }

    @GetMapping("/customer/{custName}/type/{resvType}")
    public ResponseEntity<?> getReservationsByCustomerAndType(@PathVariable String custName, @PathVariable int resvType) {
        List<Reservation> reservations = reservationService.getReservationsByCustomerAndType(custName, resvType);
        if (reservations.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("未找到客户'" + custName + "'的类型为'" + resvType + "'的预订记录");
        }
        return new ResponseEntity<>(reservations, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchReservations(@RequestParam(required = false) String custName, @RequestParam(required = false) Integer resvType) {
        List<Reservation> reservations;
        if (custName != null && resvType != null) {
            reservations = reservationService.getReservationsByCustomerAndType(custName, resvType);
        } else if (custName != null) {
            reservations = reservationService.searchReservationsByCustomer(custName);
        } else if (resvType != null) {
            reservations = reservationService.getReservationsByType(resvType);
        } else {
            reservations = reservationService.getAllReservations();
        }

        if (reservations.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("未找到符合搜索条件的预订记录");
        }
        return new ResponseEntity<>(reservations, HttpStatus.OK);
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