package com.example.reservation.entity;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;

@Data
@TableName("FLIGHTS")
public class Flight {
    @TableId(value = "flightNum", type = IdType.INPUT)
    private String flightNum;

    @TableField("price")
    private int price;

    @TableField("numSeats")
    private int numSeats;

    @TableField("numAvail")
    private int numAvail;

    @TableField("FromCity")
    private String fromCity;

    @TableField("ArivCity")
    private String arivCity;
}