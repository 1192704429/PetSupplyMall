package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.Orders;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @description: 订单管理数据传输层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@ToString
@TableName("orders")
public class OrdersDTO extends Orders {

    /**
    * 用户名
    */
    @TableField(exist = false)
    private String userName;
    /**
    * 头像
    */
    @TableField(exist = false)
    private String headImg;

    @TableField(exist = false)
    private List<OrderDetailDTO> details;

}
