package com.example.reservation.entity;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;

@Data
@TableName("HOTELS")
public class Hotel {
    @TableId(value = "location", type = IdType.INPUT)
    private String location;

    @TableField("price")
    private int price;

    @TableField("numRooms")
    private int numRooms;

    @TableField("numAvail")
    private int numAvail;
}