package com.goods.api.entity;

import com.goods.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 用户收藏表实体类
* @author: smart_front
* @create: 2023.03.16 20:20:42
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UserCollect extends BaseEntity {

    /**
    * 主键ID
    */
    private Long id;
    /**
    * 宠物ID
    */
    private Long goodId;
    /**
    * 用户ID
    */
    private Long userId;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
