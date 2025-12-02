package com.example.reservation.service;

import com.example.reservation.entity.Reservation;
import com.example.reservation.repository.ReservationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ReservationService {
    @Autowired
    private ReservationMapper reservationMapper;

    @Autowired
    private FlightService flightService;

    @Autowired
    private HotelService hotelService;

    @Autowired
    private BusService busService;

    public List<Reservation> getAllReservations() {
        return reservationMapper.selectList(null);
    }

    public Reservation getReservationByKey(String resvKey) {
        return reservationMapper.selectById(resvKey);
    }

    public List<Reservation> getReservationsByCustomer(String custName) {
        return reservationMapper.findByCustName(custName);
    }

    public List<Reservation> searchReservationsByCustomer(String nameKeyword) {
        return reservationMapper.selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Reservation>()
            .like("custName", nameKeyword));
    }

    public List<Reservation> getReservationsByType(int resvType) {
        return reservationMapper.findByResvType(resvType);
    }

    public List<Reservation> getReservationsByCustomerAndType(String custName, int resvType) {
        return reservationMapper.findByCustNameAndResvType(custName, resvType);
    }

    @Transactional
    public String makeReservation(String custName, int resvType, String resvKey) {
        boolean success = false;
        
        // 根据预订类型更新相应的可用数量
        switch (resvType) {
            case 1: // Flight
                success = flightService.reserveFlight(resvKey);
                break;
            case 2: // Hotel
                success = hotelService.reserveHotel(resvKey);
                break;
            case 3: // Bus
                success = busService.reserveBus(resvKey);
                break;
        }

        if (success) {
            // 创建预订记录
            Reservation reservation = new Reservation();
            reservation.setResvKey(UUID.randomUUID().toString());
            reservation.setCustName(custName);
            reservation.setResvType(resvType);
            reservationMapper.insert(reservation);
            return reservation.getResvKey();
        }

        return null;
    }

    @Transactional
    public boolean cancelReservation(String resvKey, int resvType, String resourceKey) {
        // 根据预订类型恢复相应的可用数量
        boolean success = false;
        switch (resvType) {
            case 1: // Flight
                success = flightService.cancelFlightReservation(resourceKey);
                break;
            case 2: // Hotel
                success = hotelService.cancelHotelReservation(resourceKey);
                break;
            case 3: // Bus
                success = busService.cancelBusReservation(resourceKey);
                break;
        }

        if (success) {
            // 删除预订记录
            reservationMapper.deleteById(resvKey);
            return true;
        }

        return false;
    }

    // 获取客户的旅行线路
    public List<Reservation> getCustomerTravelRoute(String custName) {
        return reservationMapper.findByCustName(custName);
    }

    // 检查预订线路的完整性（简单实现：检查是否同时预订了航班、酒店和大巴）
    public boolean checkRouteCompleteness(String custName) {
        List<Reservation> reservations = reservationMapper.findByCustName(custName);
        boolean hasFlight = false;
        boolean hasHotel = false;
        boolean hasBus = false;

        for (Reservation reservation : reservations) {
            switch (reservation.getResvType()) {
                case 1:
                    hasFlight = true;
                    break;
                case 2:
                    hasHotel = true;
                    break;
                case 3:
                    hasBus = true;
                    break;
            }
        }

        // 简单判断：至少预订了两种类型的服务
        return (hasFlight && hasHotel) || (hasFlight && hasBus) || (hasHotel && hasBus);
    }
}