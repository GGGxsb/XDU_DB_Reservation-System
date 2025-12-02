package com.example.reservation.entity;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;

@Data
@TableName("RESERVATIONS")
public class Reservation {
    @TableId(value = "resvKey", type = IdType.INPUT)
    private String resvKey;

    @TableField("custName")
    private String custName;

    @TableField("resvType")
    private int resvType;

    // 1: Flight, 2: Hotel, 3: Bus

    // 在MyBatis Plus中，我们通常不直接在实体中定义关联关系
    // 如果需要关联查询，可以在Mapper接口中定义方法或使用XML映射文件
}