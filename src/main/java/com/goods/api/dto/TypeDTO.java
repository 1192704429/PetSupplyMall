package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.Type;
import lombok.Data;
import lombok.ToString;

/**
* @description: 宠物分类数据传输层
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Data
@ToString
@TableName("type")
public class TypeDTO extends Type {


}
