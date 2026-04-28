package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.UserCollect;
import lombok.Data;
import lombok.ToString;

/**
* @description: 用户收藏表数据传输层
* @author: smart_front
* @create: 2023.03.16 20:20:42
*/
@Data
@ToString
@TableName("user_collect")
public class UserCollectDTO extends UserCollect {

    /**
    * 名称
    */
    @TableField(exist = false)
    private String name;
    /**
    * 单位
    */
    @TableField(exist = false)
    private String unit;
    /**
    * 单价
    */
    @TableField(exist = false)
    private String price;
    /**
    * 展示大图
    */
    @TableField(exist = false)
    private String imgUrl;

}
