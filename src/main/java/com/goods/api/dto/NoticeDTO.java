package com.goods.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.goods.api.entity.Notice;
import lombok.Data;
import lombok.ToString;

/**
* @description: 公告信息表数据传输层
* @author: wuming
* @create: 2024.05.07 14:09:31
*/
@Data
@ToString
@TableName("notice")
public class NoticeDTO extends Notice {



}
