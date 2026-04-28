package com.goods.api.entity;

import com.goods.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 订单详情实体类
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderDetail extends BaseEntity {

    /**
    * 主键ID
    */
    private Long id;
    /**
    * 宠物ID
    */
    private Long goodId;
    /**
    * 数量
    */
    private Integer num;
    /**
    * 订单ID
    */
    private Long orderId;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
