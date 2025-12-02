package com.example.reservation.repository;

import com.example.reservation.entity.Flight;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface FlightMapper extends BaseMapper<Flight> {
    @Select("SELECT * FROM FLIGHTS WHERE FromCity = #{fromCity} AND ArivCity = #{arivCity}")
    List<Flight> findByFromCityAndArivCity(@Param("fromCity") String fromCity, @Param("arivCity") String arivCity);
}