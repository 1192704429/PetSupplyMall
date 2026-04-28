package com.goods.api.entity;

import com.goods.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 用户管理实体类
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Users extends BaseEntity {

    /**
    * 主键ID
    */
    private Long id;
    /**
    * 用户名
    */
    private String userName;
    /**
    * 密码
    */
    private String passWord;
    /**
    * 收货地址
    */
    private String address;
    /**
    * 昵称
    */
    private String nickName;
    /**
    * 头像
    */
    private String headImg;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
