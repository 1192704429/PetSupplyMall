package com.goods.api.entity;

import com.goods.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 宠物信息管理实体类
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Goods extends BaseEntity {

    /**
    * 宠物ID
    */
    private Long id;
    /**
    * 名称
    */
    private String name;
    /**
    * 简介
    */
    private String info;
    /**
    * 单位
    */
    private String unit;
    /**
    * 单价
    */
    private String price;
    /**
    * 详细信息
    */
    private String detail;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 展示大图
    */
    private String imgUrl;
    /**
    * 所属分类
    */
    private Long typeId;
    /**
    * 首页推荐
    */
    private Integer isIndex;
    /**
    * 是否轮播
    */
    private Integer banner;


}
