package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.GoodsImgs;
import lombok.Data;
import lombok.ToString;

/**
* @description: 宠物图片管理数据传输层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@ToString
@TableName("good_imgs")
public class GoodsImgsDTO extends GoodsImgs {

    /**
    * 宠物名称
    */
    @TableField(exist = false)
    private String name;

}
