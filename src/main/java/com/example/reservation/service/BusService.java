package com.example.reservation.service;

import com.example.reservation.entity.Bus;
import com.example.reservation.repository.BusMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BusService {
    @Autowired
    private BusMapper busMapper;

    public List<Bus> getAllBuses() {
        return busMapper.selectList(null);
    }

    public Bus getBusByLocation(String location) {
        return busMapper.selectById(location);
    }

    public List<Bus> searchBusesByLocation(String locationKeyword) {
        return busMapper.selectList(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Bus>()
            .like("location", locationKeyword));
    }

    public Bus saveBus(Bus bus) {
        if (busMapper.selectById(bus.getLocation()) != null) {
            busMapper.updateById(bus);
        } else {
            busMapper.insert(bus);
        }
        return bus;
    }

    public void deleteBus(String location) {
        busMapper.deleteById(location);
    }

    @Transactional
    public boolean reserveBus(String location) {
        Bus bus = busMapper.selectById(location);
        if (bus != null && bus.getNumAvail() > 0) {
            bus.setNumAvail(bus.getNumAvail() - 1);
            busMapper.updateById(bus);
            return true;
        }
        return false;
    }

    @Transactional
    public boolean cancelBusReservation(String location) {
        Bus bus = busMapper.selectById(location);
        if (bus != null && bus.getNumAvail() < bus.getNumBus()) {
            bus.setNumAvail(bus.getNumAvail() + 1);
            busMapper.updateById(bus);
            return true;
        }
        return false;
    }
}