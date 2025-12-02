package com.example.reservation.entity;

import lombok.Data;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;

@Data
@TableName("CUSTOMERS")
public class Customer {
    @TableId(value = "custName", type = IdType.INPUT)
    private String custName;

    @TableField("custID")
    private String custID;
}