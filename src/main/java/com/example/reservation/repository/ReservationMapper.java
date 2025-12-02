package com.example.reservation.repository;

import com.example.reservation.entity.Reservation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ReservationMapper extends BaseMapper<Reservation> {
    @Select("SELECT * FROM RESERVATIONS WHERE custName = #{custName}")
    List<Reservation> findByCustName(@Param("custName") String custName);
    
    @Select("SELECT * FROM RESERVATIONS WHERE resvType = #{resvType}")
    List<Reservation> findByResvType(@Param("resvType") int resvType);
    
    @Select("SELECT * FROM RESERVATIONS WHERE custName = #{custName} AND resvType = #{resvType}")
    List<Reservation> findByCustNameAndResvType(@Param("custName") String custName, @Param("resvType") int resvType);
}
