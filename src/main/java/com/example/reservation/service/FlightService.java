package com.example.reservation.service;

import com.example.reservation.entity.Flight;
import com.example.reservation.repository.FlightMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class FlightService {
    @Autowired
    private FlightMapper flightMapper;

    public List<Flight> getAllFlights() {
        return flightMapper.selectList(null);
    }

    public Flight getFlightByNum(String flightNum) {
        return flightMapper.selectById(flightNum);
    }

    public List<Flight> getFlightsByRoute(String fromCity, String arivCity) {
        return flightMapper.selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Flight>()
            .eq("FromCity", fromCity)
            .eq("ArivCity", arivCity));
    }

    public List<Flight> searchFlights(String fromCityKeyword, String arivCityKeyword) {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Flight> queryWrapper = new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        if (fromCityKeyword != null && !fromCityKeyword.isEmpty()) {
            queryWrapper.like("FromCity", fromCityKeyword);
        }
        if (arivCityKeyword != null && !arivCityKeyword.isEmpty()) {
            queryWrapper.like("ArivCity", arivCityKeyword);
        }
        return flightMapper.selectList(queryWrapper);
    }

    public Flight saveFlight(Flight flight) {
        if (flightMapper.selectById(flight.getFlightNum()) != null) {
            flightMapper.updateById(flight);
        } else {
            flightMapper.insert(flight);
        }
        return flight;
    }

    public void deleteFlight(String flightNum) {
        flightMapper.deleteById(flightNum);
    }

    @Transactional
    public boolean reserveFlight(String flightNum) {
        Flight flight = flightMapper.selectById(flightNum);
        if (flight != null && flight.getNumAvail() > 0) {
            flight.setNumAvail(flight.getNumAvail() - 1);
            flightMapper.updateById(flight);
            return true;
        }
        return false;
    }

    @Transactional
    public boolean cancelFlightReservation(String flightNum) {
        Flight flight = flightMapper.selectById(flightNum);
        if (flight != null && flight.getNumAvail() < flight.getNumSeats()) {
            flight.setNumAvail(flight.getNumAvail() + 1);
            flightMapper.updateById(flight);
            return true;
        }
        return false;
    }
}