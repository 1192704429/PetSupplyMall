package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.Cart;
import lombok.Data;
import lombok.ToString;

/**
* @description: 购物车表数据传输层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@ToString
@TableName("cart")
public class CartDTO extends Cart {

    /**
    * 宠物名称
    */
    @TableField(exist = false)
    private String name;
    /**
    * 产品图片
    */
    @TableField(exist = false)
    private String imgUrl;
    /**
    * 用户昵称
    */
    @TableField(exist = false)
    private String nickName;
    /**
    * 用户头像
    */
    @TableField(exist = false)
    private String headImg;

    @TableField(exist = false)
    private String price;
    /**
     * 用户头像
     */
    @TableField(exist = false)
    private String unit;

    @TableField(exist = false)
    private Long goodsId;
}
