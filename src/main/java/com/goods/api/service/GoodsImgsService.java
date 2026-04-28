package com.goods.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.goods.api.dto.GoodsImgsDTO;

/**
* @description: 宠物图片管理业务层接口
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
public interface GoodsImgsService extends IService<GoodsImgsDTO> {

    /**
    * 默认分页方法
    * @param goodsImgsDTO
    * @return
    */
    Page<GoodsImgsDTO> basePage(GoodsImgsDTO goodsImgsDTO);

}
