package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.Goods;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @description: 宠物信息管理数据传输层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@ToString
@TableName("goods")
public class GoodsDTO extends Goods {

    /**
    * 分类名称
    */
    @TableField(exist = false)
    private String typeName;

    @TableField(exist = false)
    private List<CommentDTO> comments;

}
