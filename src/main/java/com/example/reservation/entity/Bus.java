package com.example.reservation.entity;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;

@Data
@TableName("BUS")
public class Bus {
    @TableId(value = "location", type = IdType.INPUT)
    private String location;

    @TableField("price")
    private int price;

    @TableField("numBus")
    private int numBus;

    @TableField("numAvail")
    private int numAvail;
}