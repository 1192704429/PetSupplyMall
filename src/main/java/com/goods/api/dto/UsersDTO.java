package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.Users;
import lombok.Data;
import lombok.ToString;

/**
* @description: 用户管理数据传输层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@ToString
@TableName("users")
public class UsersDTO extends Users {


}
