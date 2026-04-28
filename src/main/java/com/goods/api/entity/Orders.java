package com.goods.api.entity;

import com.goods.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 订单管理实体类
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Orders extends BaseEntity {

    /**
    * 主键ID
    */
    private Long id;
    /**
    * 订单编号
    */
    private String orderNo;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 总价
    */
    private String totalPrice;
    /**
    * 订单状态
    */
    private Integer status;
    /**
    * 用户ID
    */
    private Long userId;
    /**
    * 收货地址
    */
    private String address;


}
