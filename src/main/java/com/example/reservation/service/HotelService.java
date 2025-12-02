package com.example.reservation.service;

import com.example.reservation.entity.Hotel;
import com.example.reservation.repository.HotelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class HotelService {
    @Autowired
    private HotelMapper hotelMapper;

    public List<Hotel> getAllHotels() {
        return hotelMapper.selectList(null);
    }

    public Hotel getHotelByLocation(String location) {
        return hotelMapper.selectById(location);
    }

    public List<Hotel> searchHotelsByLocation(String locationKeyword) {
        return hotelMapper.selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Hotel>()
            .like("location", locationKeyword));
    }

    public Hotel saveHotel(Hotel hotel) {
        if (hotelMapper.selectById(hotel.getLocation()) != null) {
            hotelMapper.updateById(hotel);
        } else {
            hotelMapper.insert(hotel);
        }
        return hotel;
    }

    public void deleteHotel(String location) {
        hotelMapper.deleteById(location);
    }

    @Transactional
    public boolean reserveHotel(String location) {
        Hotel hotel = hotelMapper.selectById(location);
        if (hotel != null && hotel.getNumAvail() > 0) {
            hotel.setNumAvail(hotel.getNumAvail() - 1);
            hotelMapper.updateById(hotel);
            return true;
        }
        return false;
    }

    @Transactional
    public boolean cancelHotelReservation(String location) {
        Hotel hotel = hotelMapper.selectById(location);
        if (hotel != null && hotel.getNumAvail() < hotel.getNumRooms()) {
            hotel.setNumAvail(hotel.getNumAvail() + 1);
            hotelMapper.updateById(hotel);
            return true;
        }
        return false;
    }
}