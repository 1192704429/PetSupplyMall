package com.goods.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.goods.api.dto.TypeDTO;

/**
* @description: 宠物分类业务层接口
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
public interface TypeService extends IService<TypeDTO> {

    /**
    * 默认分页方法
    * @param typeDTO
    * @return
    */
    Page<TypeDTO> basePage(TypeDTO typeDTO);

}
