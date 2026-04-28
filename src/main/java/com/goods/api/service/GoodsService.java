package com.goods.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.goods.api.dto.GoodsDTO;

/**
* @description: 宠物信息管理业务层接口
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
public interface GoodsService extends IService<GoodsDTO> {

    /**
    * 默认分页方法
    * @param goodsDTO
    * @return
    */
    Page<GoodsDTO> basePage(GoodsDTO goodsDTO);

}
