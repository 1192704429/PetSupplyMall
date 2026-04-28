package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.Admins;
import lombok.Data;
import lombok.ToString;

/**
* @description: 管理员管理数据传输层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@ToString
@TableName("admins")
public class AdminsDTO extends Admins {


}
