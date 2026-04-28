package com.goods.api.entity;

import com.goods.api.common.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 宠物图片管理实体类
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class GoodsImgs extends BaseEntity {

    /**
    * 图片编号
    */
    private Long id;
    /**
    * 图片链接
    */
    private String imgUrl;
    /**
    * 宠物ID
    */
    private Long goodId;


}
