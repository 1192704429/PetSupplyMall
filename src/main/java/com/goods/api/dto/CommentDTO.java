package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.Comment;
import lombok.Data;
import lombok.ToString;

/**
* @description: 订单评价数据传输层
* @author: beautyAuthor
* @create: 2024.11.13 11:28:25
*/
@Data
@ToString
@TableName("comment")
public class CommentDTO extends Comment {

    /**
    * 订单号
    */
    @TableField(exist = false)
    private String orderNo;
    /**
    * 标题
    */
    @TableField(exist = false)
    private String name;
    /**
    * 昵称
    */
    @TableField(exist = false)
    private String nickName;
    /**
    * 头像
    */
    @TableField(exist = false)
    private String headImg;

}
