package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.OrderDetail;
import lombok.Data;
import lombok.ToString;

/**
* @description: 订单详情数据传输层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@ToString
@TableName("order_detail")
public class OrderDetailDTO extends OrderDetail {

    /**
    * 产品名称
    */
    @TableField(exist = false)
    private String name;
    /**
    * 展示大图
    */
    @TableField(exist = false)
    private String imgUrl;
    @TableField(exist = false)
    private String price;
    @TableField(exist = false)
    private String unit;

}
